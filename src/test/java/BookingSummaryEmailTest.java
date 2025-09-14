package tests;

import org.junit.jupiter.api.Test;
import utils.EmailSummarySender;
import java.nio.file.Path;

public class BookingSummaryEmailTest {

    @Test
    void sendEmailSummary() {
        String username = "testfspavelclient2@yandex.ru";
        String password = "qixggwkvsfauxpja"; // пароль приложения
        String recipient = "pavel.yatmanov@fstravel.com";

        EmailSummarySender sender = new EmailSummarySender(username, password, recipient);
        sender.sendSummary(Path.of("build/booking-summary/summary.txt"));
    }
}
