import com.codeborne.selenide.*;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.AllPages;
//import pages.TelegramBotSender;

import java.util.HashSet;
import java.util.Set;

import static com.codeborne.selenide.Selenide.*;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

@ExtendWith(utils.BookingTestWatcher.class)
public class ExcursionsBooking {

   @BeforeAll
    public static void setup() {
        ChromeOptions options = new ChromeOptions();

        // headless для разных версий Chrome
        options.addArguments("--headless=new");
        options.addArguments("--headless");

        // маскировкаaaaаа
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

        // автоматические вложения в Allure при падениях
    //    SelenideLogger.addListener("AllureSelenide",
      //          new AllureSelenide()
        //                .screenshots(true)
          //              .savePageSource(true));

        //   Configuration.headless = false;
    }

    @Test
    @Story("Бронирование экскурсий с авторизацией в корзине")
    @Owner("Pavel Yatmanov")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Бронирование экскурсий с авторизацией в корзине")
    void excursionsBooking() {

    /*   Configuration.browser = "chrome";
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = true; */



        utils.StepLogger.setStep("Открытие страницы");
        Selenide.open("https://fstravel.com/searchexcursions");
        AllPages allPages = new AllPages();


        switchTo().defaultContent();
        allPages.dismissFlocktoryOverlays();
        allPages.closingBanner();
        allPages.closeBanner();
        allPages.closeBannerIfPresent();
        sleep(1500);

        utils.StepLogger.setStep("Выбор Страна/город");
        allPages.searchHotelServices();
        System.out.println("Страна отправления/город прибытия выбраны");

        utils.StepLogger.setStep("Выбор дат в календаре");
        allPages.selectRandomDateFromCalendarExc();

        utils.StepLogger.setStep("Выполнение поиска");
        $("button.v-search-button").click();
        System.out.println("Поиск выполнен");


        sleep(1000);
        allPages.dismissFlocktoryOverlays();
        allPages.closeBannerVarvara();
        allPages.closeBanner();
        sleep(500);
        allPages.closeBannerVarvara2();
        allPages.closeBanner();

        utils.StepLogger.setStep("Открытие карточки из выдачи");
        allPages.chooseRandomResultCard2();
        System.out.println("Случайная карточка из выдачи раскрыта");
        allPages.closeBanner();

        sleep(2000);
        allPages.closeBanner();

        utils.StepLogger.setStep("Выбор даты из карточки");
        allPages.pickFirstAvailableDateInExcursionModal();
        System.out.println("Первая доступаня дата из карточки календаря выбрана");
        allPages.closeBanner();

        Set<String> handlesBeforeCart = new HashSet<>(getWebDriver().getWindowHandles());
        allPages.addToBag();
        AllPages.switchToNewCartTab(handlesBeforeCart);
        System.out.println("Корзина, вкладка: " + getWebDriver().getCurrentUrl());
        sleep(2000);
        allPages.closeBanner();
        sleep(1000);
        allPages.closeBanner();

        utils.StepLogger.setStep("Авторизация в корзине");
        allPages.authInBag();
        System.out.println("Авторизация в корзине выполнена");

        utils.StepLogger.setStep("Заполнение данных о туристах");
        allPages.addTorristInfo();
        System.out.println("Данные по туристам заполнены");

        utils.StepLogger.setStep("Бронирование");
        allPages.booking();
        allPages.telegramSend("✅ Бронирование Экскурсий выполнено успешно, номер бронирования: ");
    }

    @Attachment(value = "{name}", type = "image/png")
    public byte[] attachScreenshot(String name) {
        return ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);

    }
}