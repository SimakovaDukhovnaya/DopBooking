package utils;

import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class EmailSummarySender {

    private final String username; // твой email
    private final String password; // пароль
    private final String recipient; // кому отправляем

    public EmailSummarySender(String username, String password, String recipient) {
        this.username = username;
        this.password = password;
        this.recipient = recipient;
    }

    public void sendSummary(Path summaryFile) {
        try {
            if (!Files.exists(summaryFile)) {
                String plain = "Файл summary.txt не найден";
                String html = "<html><body><p>Файл <b>summary.txt</b> не найден</p></body></html>";
                sendEmail("Booking Test Summary", plain, html);
                return;
            }

            List<String> lines = Files.readAllLines(summaryFile);
            if (lines.isEmpty()) {
                String plain = "Все тесты выполнены успешно ✅ (summary.txt пустой)";
                String html = "<html><body><p>Все тесты выполнены успешно ✅ (summary.txt пустой)</p></body></html>";
                sendEmail("Booking Test Summary", plain, html);
                return;
            }

            String plainText = buildPlainText(lines);
            String html = buildHtml(lines);
            sendEmail("Booking Test Summary", plainText, html);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // plain text версия (fallback для клиентов без HTML)
    private String buildPlainText(List<String> lines) {
        StringBuilder sb = new StringBuilder();
        List<String> numbers = new ArrayList<>();
        Pattern p = Pattern.compile("(\\d{6,})");
        for (String line : lines) {
            sb.append(line).append("\n\n"); // пустая строка — отступ
            Matcher m = p.matcher(line);
            while (m.find()) numbers.add(m.group(1));
        }
        sb.append("Список броней на отмену: ");
        for (int i = 0; i < numbers.size(); i++) {
            sb.append(numbers.get(i));
            if (i < numbers.size() - 1) sb.append(" ");
        }
        return sb.toString();
    }

    // HTML версия с жирными номерами и пустой строкой между блоками
    private String buildHtml(List<String> lines) {
        StringBuilder sb = new StringBuilder();
        sb.append("<html><body style=\"font-family: Arial, sans-serif; font-size:14px;\">");

        List<String> numbers = new ArrayList<>();
        Pattern p = Pattern.compile("(\\d{6,})");

        for (String line : lines) {
            String escaped = escapeHtml(line);
            // выделяем числа (6 или более цифр) жирным
            String formatted = escaped.replaceAll("(\\d{6,})", "<b>$1</b>");
            sb.append("<p>").append(formatted).append("</p>"); // блок + перенос
            sb.append("<br/>"); // дополнительная пустая строчка

            Matcher m = p.matcher(line);
            while (m.find()) numbers.add(m.group(1));
        }

        sb.append("<p><b>Список броней на отмену:</b> ");
        for (int i = 0; i < numbers.size(); i++) {
            sb.append("<b>").append(numbers.get(i)).append("</b>");
            if (i < numbers.size() - 1) sb.append(" ");
        }
        sb.append("</p>");

        sb.append("</body></html>");
        return sb.toString();
    }

    // простое HTML-экранирование
    private String escapeHtml(String text) {
        if (text == null) return "";
        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    // Отправка письма: multipart alternative (plain + html)
    private void sendEmail(String subject, String plainText, String html) {
        Properties props = new Properties();
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");       // STARTTLS
        props.put("mail.smtp.starttls.required", "true");     // опционально
        props.put("mail.smtp.host", "webmail.fstravel.com");  // корпоративный SMTP
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.ssl.trust", "webmail.fstravel.com");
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

            // plain part
            MimeBodyPart textPart = new MimeBodyPart();
            textPart.setText(plainText, "utf-8");

            // html part
            MimeBodyPart htmlPart = new MimeBodyPart();
            htmlPart.setContent(html, "text/html; charset=UTF-8");

            Multipart multipart = new MimeMultipart("alternative");
            multipart.addBodyPart(textPart);
            multipart.addBodyPart(htmlPart);

            message.setContent(multipart);

            Transport.send(message);
            System.out.println("📧 Email sent successfully (HTML + plain text fallback).");
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}
