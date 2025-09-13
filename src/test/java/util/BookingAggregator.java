package utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.Collections;
import java.util.List;

public class BookingAggregator {
    private static final Path DIR = Paths.get("build", "booking-summary");
    private static final Path FILE = DIR.resolve("summary.txt");

    // Добавить запись в файл
    public static synchronized void append(String testName, String bookingNumber) {
        try {
            Files.createDirectories(DIR);
            String line = String.format("%s %s%n", testName, bookingNumber);
            Files.write(FILE, line.getBytes(StandardCharsets.UTF_8),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Прочитать все строки
    public static synchronized List<String> readAll() {
        try {
            if (!Files.exists(FILE)) return Collections.emptyList();
            return Files.readAllLines(FILE, StandardCharsets.UTF_8);
        } catch (IOException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    // Очистить файл (удалить)
    public static synchronized void clear() {
        try {
            if (Files.exists(FILE)) Files.delete(FILE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Получить путь к файлу summary.txt
    public static Path getSummaryFile() {
        return FILE;
    }
}
