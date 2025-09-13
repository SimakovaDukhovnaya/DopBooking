package tests;

import org.junit.jupiter.api.Test;
import utils.BookingAggregator;

public class InitBookingTests {

    @Test
    void init() {
        BookingAggregator.clear();
    }
}
