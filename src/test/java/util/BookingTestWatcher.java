package utils;

import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.util.Optional;

public class BookingTestWatcher implements TestWatcher {

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        String testName = context.getDisplayName(); // название теста
        String step = utils.StepLogger.getStep();
        if (step == null) step = "Неизвестный шаг";

        // Записываем в файл
        utils.BookingAggregator.append("❌ " + testName, "не выполнено, ошибка на шаге: " + step);

        // Можно почистить шаг после записи
        utils.StepLogger.clear();
    }

    @Override
    public void testSuccessful(ExtensionContext context) {
        // Чистим шаг после успешного теста
        utils.StepLogger.clear();
    }

    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        StepLogger.clear();
    }

    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        StepLogger.clear();
    }
}
