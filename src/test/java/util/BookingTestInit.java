package utils;

import org.junit.jupiter.api.BeforeAll;

public class BookingTestInit {

    @BeforeAll
    public static void init() {
        utils.BookingAggregator.clear(); // очищаем файл перед всеми тестами
    }
}
