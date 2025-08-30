import com.codeborne.selenide.*;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.AllPages;
//import pages.TelegramBotSender;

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


     System.out.println("Страна/город выбраны");

        $("button.v-search-button").click();
        System.out.println("Поиск");

    }
}