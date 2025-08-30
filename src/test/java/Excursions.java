import com.codeborne.selenide.*;
import com.codeborne.selenide.selector.ByText;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
//import pages.TelegramBotSender;

import static com.codeborne.selenide.Selenide.*;

import java.time.Duration;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static java.nio.channels.Selector.open;


public class Excursions {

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
    void bookingExcursionsFull() {

/*
        // Для локального запуска с открытым браузером
        Configuration.browser = "chrome";
        Configuration.pageLoadStrategy = "eager";
        Configuration.browserSize = "1920x1080";
        Configuration.holdBrowserOpen = true;
*/










        Selenide.open("https://fstravel.com/searchexcursions");
System.out.println("Страница открыта");

//Выполнение поиска
        $("div[class=v-departure__pinput]").click();
        $$("[data-v-7cc930c8].v-departure__elem").findBy(Condition.text("Турция")).click();
        System.out.println("поиск выполнен");


        /*
        sleep(1000);
        $("[data-v-08a2bd6c].calendar__field-title").click();
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        $(byText("2")).click();
        $(byText("10")).click();
        $("[data-v-4fdad086].v-tourists__pinput").click();
        $("[data-v-4fdad086].v-icon-minus_square").click();
        $("button.v-search-button").click();
        System.out.println("Поиск выполнен");

        //Закрытие всплывающего Попап
        if ($$("div.popmechanic-close").size() > 0) {
            $("div.popmechanic-close").click();
        }

        sleep(2000);

        //Закрытие всплывающего Попап
        if ($$("div.popmechanic-close").size() > 0)
        {
            $("div.popmechanic-close").click();
        }

//Выбор карточки из выдачи
        ElementsCollection cards_of_vidacha = $$("div.excursion-card__content").shouldHave(CollectionCondition.sizeGreaterThan(1));  // Ждём, пока появятся карточки
        cards_of_vidacha.get(1).$("button").click();
        System.out.println("Выдача отображается");

//Открытие календаря и выбор 9го числа
        $("div[data-v-26c18107].calendar__field-dates").click();
        $$("[data-v-26c18107].calendar-popup__text").findBy(Condition.text("9")).click();

        //Закрытие всплывающего Попап
        if ($$("div.popmechanic-close").size() > 0) {
            $("div.popmechanic-close").click();
        }


        sleep(1000);

        //Закрытие всплывающего Попап
        if ($$("div.popmechanic-close").size() > 0)
        {
            $("div.popmechanic-close").click();
        }

        System.out.println("Попап экскурсии открыт, дата выбрана");

//Добавление в корзину
        $("button[class=excursion-modal-main__buttons-btn]").shouldHave(Condition.visible).click();
        //sleep(1000);
        sleep(10000);

        switchTo().window(1);


        //Закрытие всплывающего Попап
        if ($$("div.popmechanic-close").size() > 0) {
            $("div.popmechanic-close").click();
        }


        sleep(3000);

        //Закрытие всплывающего Попап
        if ($$("div.popmechanic-close").size() > 0) {
            $("div.popmechanic-close").click();
        }


        System.out.println("Переход в новую вкладку выполнен, экскурсия добавлена в корзину");

//Выполнение авторизации
        $("div[data-v-17ed79cc].v-btn-yellow").click();
        $("[type=email]").setValue("testfsJavaTest@yandex.ru"); // Вводим логин
        $("[type=password]").setValue("Abonent13!");
        $("[type=submit]").click();

        sleep(1000);

        System.out.println("Авторизация в корзине выполнена");

//Заполнение данных о туристах
        $("input[id=place][name=place]").shouldBe(Condition.visible).setValue("Автотесты улица");
        sleep(1000);
        $("#lastName").shouldBe(Condition.visible, Duration.ofSeconds(5)).setValue("АвтоИванов");
        sleep(1000);
        $("#firstName").shouldBe(Condition.visible, Duration.ofSeconds(5)).setValue("АвтоСергей");
        sleep(1000);
        $("#middleName").shouldBe(Condition.visible, Duration.ofSeconds(5)).setValue("АвтоИванович");
        sleep(1000);
        $("#lastName").shouldBe(Condition.visible, Duration.ofSeconds(5)).setValue("АвтоИванов");
        $(byText("Номер документа")).parent().$("input").setValue("124416");
        $(byText("Cерия документа")).parent().$("input").setValue("1234");

        System.out.println("Данные о туристах в корзине заполнены");


//Нажатие на забронировать
 /*   $("div.theme-yellow-booking")
                .shouldHave(Condition.visible, Duration.ofSeconds(10))
        .click();


    sleep(10000);


        String bookingText = $("h4.bookingPay__header-text")
                .shouldBe(Condition.exist, Duration.ofSeconds(20))   // ждем появления в DOM
                .shouldBe(Condition.visible, Duration.ofSeconds(10)) // и появления на экране
                .getText();

        String bookingNumber = bookingText.replaceAll("\\D+", ""); // извлекаем только цифры
        System.out.println("Номер бронирования: " + bookingNumber);




// Создание отчета
        String report = "Бронирование экскурсий выполнено успешно!\n" +
                "1. Поиск экскурсии выполнен.\n" +
                "2. Карточка экскурсии из выдачи раскрыта.\n" +
                "3. Даты в карточке экскурсии выбраны.\n" +
                "4. Экскурсия добавлена в корзину.\n" +
                "5. Переход в корзину выполнен.\n" +
                "6. Авторизация в корзине выполнена.\n" +
                "7. Данные о туристах заполнены.\n";
        //  /   "8. Бронирование выполнено. Номер бронирования: " + bookingNumber;

// Отправка отчета в Telegram
        //TelegramBotSender.sendMessage(report);  */


    }
    }

