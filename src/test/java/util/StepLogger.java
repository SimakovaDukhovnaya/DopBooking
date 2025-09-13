package utils;

public class StepLogger {

    // Хранение шага отдельно для каждого потока (на случай параллельных тестов)
    private static final ThreadLocal<String> currentStep = new ThreadLocal<>();

    // Устанавливаем текущий шаг
    public static void setStep(String step) {
        currentStep.set(step);
    }

    // Получаем текущий шаг
    public static String getStep() {
        return currentStep.get();
    }

    // Можно сбросить шаг (например, после окончания теста)
    public static void clear() {
        currentStep.remove();
    }
}
