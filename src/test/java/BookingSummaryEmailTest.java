package tests;

import org.junit.jupiter.api.Test;
import utils.EmailSummarySender;
import java.nio.file.Path;
import java.util.Map;

public class BookingSummaryEmailTest {

    @Test
    void sendEmailSummary() {
        Map<String,String> env = System.getenv();
        String username = env.getOrDefault("SMTP_USER", "dopbooking@fstravel.com");
        String password = env.getOrDefault("SMTP_PASS", "SJv?h7$EYRocOJR");
        String recipient = env.getOrDefault("SMTP_TO", "add.features@fstravel.com");

        EmailSummarySender sender = new EmailSummarySender(username, password, recipient);
        sender.sendSummary(Path.of("build/booking-summary/summary.txt"));
    }
}
