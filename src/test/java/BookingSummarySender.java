package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.TelegramBotSender;
import utils.BookingAggregator;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Одна отбивка в Telegram: строки как на скрине (✅ … номер бронирования: N), без скринов по каждому тесту.
 * Каждый сценарий только дописывает строку через {@link pages.AllPages#telegramSend(String)} в файл;
 * этот тест запускается последним (см. {@code .gitlab-ci.yml}).
 */
public class BookingSummarySender {

    @Test
    @DisplayName("Отправить сводку бронирований в Telegram")
    void sendBookingSummary() {
        List<String> lines = BookingAggregator.readAll();
        if (lines.isEmpty()) {
            TelegramBotSender.sendMessage("Файл с результатами бронирований пуст или не найден.");
            return;
        }
        String message = lines.stream()
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .collect(Collectors.joining("\n"));
        TelegramBotSender.sendMessage(message);
    }
}
