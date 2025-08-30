import com.codeborne.selenide.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.AllPages;
import pages.TelegramBotSender;
import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.Selenide;
import io.qameta.allure.*;


import java.time.Duration;
import java.util.Random;

import static com.codeborne.selenide.Selenide.*;

import static com.codeborne.selenide.Selectors.byText;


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

    @Test
void bookingHotelServices() {

        Selenide.open("https://fstravel.com/searchhotelservices");
        System.out.println("Страница открыта");

        AllPages allPages = new AllPages();
        allPages.searchHotelServices();

        $$("div.v-departure__body .v-departure__elem")
                     .findBy(Condition.text("Анталья"))
                     .shouldBe(Condition.visible)
                     .click();

System.out.println("Страна отправления/город прибытия выбраны");

        $$(".calendar__field")
                .findBy(Condition.text("Дата"))
                .$(".calendar__field-button")
                .shouldBe(Condition.visible, Duration.ofSeconds(10)) .click();
System.out.println("Календарь открыт");
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        ElementsCollection dates = $$("div.calendar-popup span.calendar-popup__text");
        dates.get(new Random().nextInt(dates.size())).click();
System.out.println("Даты выбраны");
     System.out.println("Страна/город выбраны");

        $("button.v-search-button").click();
        System.out.println("Поиск");

    }
}