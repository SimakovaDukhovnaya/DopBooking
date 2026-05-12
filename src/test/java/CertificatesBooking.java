import com.codeborne.selenide.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.AllPages;
import pages.TelegramBotSender;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.*;
import static com.codeborne.selenide.Selenide.sleep;


import java.time.Duration;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

import static com.codeborne.selenide.Selenide.*;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

@ExtendWith(utils.BookingTestWatcher.class)
public class CertificatesBooking {

  @BeforeAll
    public static void setup() {
        ChromeOptions options = new ChromeOptions();
        // headless для разных версий Chrome
        options.addArguments("--headless=new");

        // маскировка от детекторов
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) "
                + "AppleWebKit/537.36 (KHTML, like Gecko) "
                + "Chrome/115.0.0.0 Safari/537.36");

        // стабильность в CI
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");


        Configuration.browser = "chrome";
        Configuration.browserCapabilities = options;

        // Selenide настройки
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = null; // уже через ChromeOptions задаём размер
        Configuration.timeout = 10000; // тайм-аут ожидания элементов 10 сек
    }


    //   Configuration.headless = false;



    @Test
    @Story("Бронирование Сертификатов с авторизацией в корзине")
    @Owner("Pavel Yatmanov")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Бронирование Сертификатов с авторизацией в корзине")
    public void certificatesBooking() {

    /*  Configuration.browser = "chrome";
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = true; */


        utils.StepLogger.setStep("Открытие страницы");
        open("https://fstravel.com/certificates");
        System.out.println("Страница открыта");
        sleep(5000);

        refresh();
        sleep(5000);
        refresh();

        AllPages allPages = new AllPages();
        allPages.closingBanner();
        allPages.closeBanner();
        allPages.closeBanner();
        refresh();
        sleep(7000);
        System.out.println("Слип 7");
        refresh();
        System.out.println("рефреш");
        sleep(7000);
        System.out.println("Слип 7");
        refresh();
        System.out.println("Рефреш");
        sleep(7000);
        System.out.println("Слип 7");

        sleep(5000);

        allPages.closingBanner();

        utils.StepLogger.setStep("Выбор суммы сертификата");
        $(".v-icon-chevron-down-bold").shouldBe(Condition.visible, Duration.ofSeconds(10)).click();
        $(byText("10 ₽")).shouldBe(Condition.visible, Duration.ofSeconds(5)).click();
        sleep(2000);
        allPages.closingBanner();
        System.out.println("Сумма сертификата выбрана");

        utils.StepLogger.setStep("Заполнение данных Отправителя/получателя");
        $$("input#name.form__field").get(0).setValue("Иванов Иван Иванович");
        $$("input#name.form__field").get(1).setValue("Петрова Анна Ивановна");
        $$("input.vti__input").get(0).setValue("7900123456");
        $$("input.vti__input").get(1).setValue("7900123456");
        $$("input.form__field#email").get(0).setValue("javaFsAutotest@fstravel.com");
        $$("input.form__field#email").get(1).setValue("javaFsAutotest@fstravel.com");

        Set<String> handlesBeforeCart = new HashSet<>(getWebDriver().getWindowHandles());
        $(byText("Добавить в корзину")).click();
        System.out.println("Данные Отправителя/Получателя заполнены");

        switchToNewCartTab(handlesBeforeCart);
        System.out.println("Корзина, новая вкладка: " + getWebDriver().getCurrentUrl());
        sleep(5000);

        utils.StepLogger.setStep("Авторизация в корзине");
        allPages.authInBag();
        System.out.println("Авторизация выполнена");


        utils.StepLogger.setStep("Заполнение данных о туристе");
        allPages.addToristinfoCertificates();
        System.out.println("Данные по туристу в корзине заполнены");

        refresh();
        sleep(2000);

        allPages.addToristinfoCertificates();
//refresh();
//sleep(2000);
  //      allPages.addToristinfoCertificates();
//sleep(2000);
        allPages.addToristinfoCertificates();


      //  sleep(4000);


        utils.StepLogger.setStep("Бронирование");
        allPages.bookingCertificates();
        sleep(3000); //23



        allPages.telegramSend("✅ Бронирование Сертификата выполнено успешно, номер бронирования: ");

    }

    @Attachment(value = "{name}", type = "image/png")
    public byte[] attachScreenshot(String name) {
        return ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
    }

    /** Корзина всегда в новой вкладке — ждём появление handle и переключаемся (не {@code window(1)}). */
    private static void switchToNewCartTab(Set<String> handlesBeforeClick) {
        long deadline = System.currentTimeMillis() + 30_000;
        while (System.currentTimeMillis() < deadline) {
            Set<String> now = getWebDriver().getWindowHandles();
            if (now.size() > handlesBeforeClick.size()) {
                for (String h : now) {
                    if (!handlesBeforeClick.contains(h)) {
                        getWebDriver().switchTo().window(h);
                        return;
                    }
                }
            }
            sleep(300);
        }
        throw new AssertionError("Не открылась вкладка корзины: число вкладок не увеличилось за 30 с");
    }
}

