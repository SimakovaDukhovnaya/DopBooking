package tests;

import org.junit.jupiter.api.Test;
import utils.EmailSummarySender;
import java.nio.file.Path;
import java.util.Map;

public class BookingSummaryEmailTest {

    @Test
    void sendEmailSummary() {
        Map<String,String> env = System.getenv();
        String username = env.getOrDefault("SMTP_USER", "pavel.yatmanov@fstravel.com");
        String password = env.getOrDefault("SMTP_PASS", "pVdX$Z8eMifIWvDd");
        String recipient = env.getOrDefault("SMTP_TO", "pavel.yatmanov@fstravel.com");

        EmailSummarySender sender = new EmailSummarySender(username, password, recipient);
        sender.sendSummary(Path.of("build/booking-summary/summary.txt"));
    }
}
