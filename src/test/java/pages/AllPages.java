package pages;
import com.codeborne.selenide.*;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.codeborne.selenide.ElementsCollection;
import java.io.File;
import java.nio.file.Files;
import java.time.Duration;
import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

import java.util.Random;




public class AllPages {

    //Общие

    public void authInBag (){
        $("div.v-btn-yellow").shouldHave(Condition.text("Войти или зарегистрироваться")).click();
        $("[type=email]").setValue("testfsJavaTest@yandex.ru"); // Вводим логин
        $("[type=password]").setValue("Abonent13!");
        $("[type=submit]").click();
    }


public void addTorristInfo (){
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
}


public void booking(){
    $("div.theme-yellow-booking")
            .shouldHave(Condition.visible, Duration.ofSeconds(10))
            .click();
}


    // Экскурсии

    public void searchExcursions() {
        $("div[class=v-departure__pinput]").click();
        $$("[data-v-7cc930c8].v-departure__elem").findBy(Condition.text("Турция")).click();
    }


    // Услуги в отели


    //Выбор Турция - Алания
    public void searchHotelServices() {
        $$("div.v-departure__main").get(0).click();
        $$("div.v-departure__body .v-departure__elem").findBy(Condition.text("Турция")).click();
        sleep(3000);
        $$("div.v-departure__main").get(1).click();
        $$("div.v-departure__body .v-departure__elem")
                .findBy(Condition.text("Анталья"))
                .shouldBe(Condition.visible)
                .click();
    }

    public void selectRandomDateFromCalendar() {
        $$(".calendar__field")
                .findBy(Condition.text("Дата"))
                .$(".calendar__field-button")
                .shouldBe(Condition.visible, Duration.ofSeconds(10)).click();
        System.out.println("Календарь открыт");
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        ElementsCollection dates = $$("div.calendar-popup span.calendar-popup__text");
        dates.get(new Random().nextInt(dates.size())).click();
    }


    public void chooseRandomResultCard() {
        ElementsCollection hotelServiceCards = $$("button.excursion-card__content-btn");
        hotelServiceCards.get(new Random().nextInt(hotelServiceCards.size())).click();
    }


    public void closeBanner() {
        if ($$("div.popmechanic-close").size() > 0) {
            $("div.popmechanic-close").click();
            System.out.println("Баннер закрыт");
        }


    }

    public void selectFirstAvailableDateFromCardCalendar(){
        $("div[searchaffiliation=tourSearch]").click();
        $$("div.calendar-popup__cell-case")
                .exclude(Condition.cssClass("calendar-popup__cell-gray")) // убрали серые
                .first() // берём первый из оставшихся
                .click();
        $("button[class=excursion-modal-main__buttons-btn]").click();
    }

    public void telegramSend(){
        String bookingText = $("h4.bookingPay__header-text")
                .shouldBe(Condition.exist, Duration.ofSeconds(20))
                .shouldBe(Condition.visible, Duration.ofSeconds(10))
                .getText();
        String bookingNumber = bookingText.replaceAll("\\D+", "");
        System.out.println("Номер бронирования: " + bookingNumber);

        String message = """
Бронирование услуги выполнено успешно!
1. Параметры поиска выставлены.
2. Карточка услуги из выдачи раскрыта.
3. Даты в карточке услугм выбраны.
4. Услуга добавлена в корзину.
5. Переключение на новую вкладку выполнено.
6. Авторизация в корзине выполнена.
7. Данные о туристах заполнены.
8. Номер бронирования: %s
""".formatted(bookingNumber);

        try {
            File screenshotFile = Screenshots.takeScreenShotAsFile();
            byte[] screenshot = Files.readAllBytes(screenshotFile.toPath());
            TelegramBotSender.sendMessageWithScreenshot(message, screenshot);
        } catch (Exception e) {
            e.printStackTrace();
        }
    } // ← вот тут закрываем метод telegramSend()

    @Attachment(value = "{name}", type = "image/png")
    public byte[] attachScreenshot(String name) {
        return ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
    }
    }



