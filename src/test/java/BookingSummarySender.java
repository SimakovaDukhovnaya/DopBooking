package utils;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Properties;

public class EmailSummarySender {

    private final String username;   // твой email
    private final String password;   // пароль приложения
    private final String recipient;  // кому отправляем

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
            System.err.println("❌ Ошибка при чтении summary.txt: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void sendEmail(String subject, String text) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.host", "smtp.yandex.ru");
        props.put("mail.smtp.port", "465");
        props.put("mail.smtp.ssl.enable", "true");
        props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
        props.put("mail.smtp.ssl.trust", "smtp.yandex.ru"); // важно для CI Docker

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
            System.out.println("📧 Email успешно отправлен через Yandex!");

        } catch (MessagingException e) {
            System.err.println("❌ Ошибка при отправке email: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
