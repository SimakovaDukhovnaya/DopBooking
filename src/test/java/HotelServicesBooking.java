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
import java.util.Random;

import static com.codeborne.selenide.Selenide.*;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

@ExtendWith(utils.BookingTestWatcher.class)
public class HotelServicesBooking {

 @BeforeAll
    public static void setup() {
        ChromeOptions options = new ChromeOptions();

        // headless для разных версий Chrome
        options.addArguments("--headless=new");
        options.addArguments("--headless");

        // маскировка
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("user-agent=Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) "
                + "AppleWebKit/537.36 (KHTML, like Gecko) "
                + "Chrome/115.0.0.0 Safari/537.36");

        // стабильность в CI
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");

        Configuration.browser = "chrome";
        Configuration.browserCapabilities = options;
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = "1920x1080";

        //   Configuration.headless = false;
    }

    @Test @Story("Бронирование Услуг в отели с авторизацией в корзине")
    @Owner("Pavel Yatmanov")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Бронирование Услуг в отели с авторизацией в корзине")
    void bookingHotelServices() {

      /*  Configuration.browser = "chrome";
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = true;

        Selenide.open("https://fstravel.com/searchhotelservices");
        System.out.println("Страница открыта");
        AllPages allPages = new AllPages();
*/

        Selenide.open("https://fstravel.com/searchhotelservices");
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

        allPages.searchHotelServices();


        System.out.println("Страна отправления/город прибытия выбраны");


        allPages.selectRandomDateFromCalendar();

        //Нажатие на Поиск
        $("button.v-search-button").click();
        System.out.println("Поиск выполнен");




sleep(1000);
allPages.closeBannerVarvara();
allPages.closeBanner();
sleep(1000);
allPages.closeBannerVarvara2();
allPages.closeBanner();


        allPages.chooseRandomResultCard2();
        System.out.println("Случайная карточка из выдачи раскрыта");

        allPages.selectFirstAvailableDateFromCardCalendar();
        System.out.println("Первая доступаня дата из карточки календаря выбрана");


        switchTo().window(1);
        sleep(2000);
        allPages.closeBanner();
        sleep(1000);
        allPages.closeBanner();
        allPages.authInBag();
        System.out.println("Авторизация в корзине выполнена");

        allPages.addTorristInfo();
        System.out.println("Данные по туристам заполнены");

        allPages.booking();



        allPages.telegramSend("✅ Бронирование Услуги в Отели выполнено успешно, номер бронирования: , переход на оплату выполнен");

    }

    @Attachment(value = "{name}", type = "image/png")
    public byte[] attachScreenshot(String name) {
        return ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
    }
}
