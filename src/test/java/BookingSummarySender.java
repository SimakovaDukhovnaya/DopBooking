package tests;

import org.junit.jupiter.api.Test;
import utils.BookingAggregator;
import pages.TelegramBotSender;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BookingSummarySender {

    @Test
    void sendBookingSummary() {
        Path summaryFile = BookingAggregator.getSummaryFile();

        try {
            if (Files.exists(summaryFile)) {
                String message = Files.readString(summaryFile);
                TelegramBotSender.sendMessage(message);
            } else {
                TelegramBotSender.sendMessage("Файл с результатами бронирований не найден!");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
