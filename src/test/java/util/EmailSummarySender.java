package utils;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Properties;

public class EmailSummarySender {

    private final String username; // твой email
    private final String password; // пароль (app-password или обычный)
    private final String recipient; // кому отправляем

    public EmailSummarySender(String username, String password, String recipient) {
        this.username = username;
        this.password = password;
        this.recipient = recipient;
    }

    public void sendSummary(Path summaryFile) {
        try {
            List<String> lines = Files.readAllLines(summaryFile);
            String text = String.join("\n", lines);
            if (text.isBlank()) {
                text = "Все тесты выполнены успешно ✅ (summary.txt пустой)";
            }
            sendEmail("Booking Test Summary", text);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // <-- здесь меняем только props (оставляем сигнатуру метода)
    private void sendEmail(String subject, String text) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");       // STARTTLS
        props.put("mail.smtp.starttls.required", "true");     // опционально, жёсткая проверка
        props.put("mail.smtp.host", "webmail.fstravel.com");  // корпоративный SMTP
        props.put("mail.smtp.port", "587");                   // порт STARTTLS
        props.put("mail.smtp.ssl.trust", "webmail.fstravel.com"); // доверять сертификату
        props.put("mail.smtp.connectiontimeout", "10000");
        props.put("mail.smtp.timeout", "10000");

        Session session = Session.getInstance(props, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(username));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipient));
            message.setSubject(subject);
            message.setText(text);

            Transport.send(message);
            System.out.println("📧 Email sent successfully via corporate SMTP (STARTTLS)!");
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
