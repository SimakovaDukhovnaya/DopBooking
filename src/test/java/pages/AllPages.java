package pages;
import com.codeborne.selenide.*;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import com.codeborne.selenide.ElementsCollection;
import java.io.File;
import java.nio.file.Files;
import java.time.Duration;
import com.codeborne.selenide.Condition;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.actions;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

import java.util.Arrays;
import java.util.List;
import java.util.Random;




public class AllPages {

    //Общие

    @Step("Авторизация в корзине")
    public void authInBag() {
        openCartLoginDialog();
        Duration wait = Duration.ofSeconds(12);
        $("input[name='LoginInput.Email']").shouldBe(visible, wait).shouldBe(enabled, wait)
                .setValue("testfsJavaTest@yandex.ru");
        $("input[name='LoginInput.Password']").shouldBe(visible, wait).shouldBe(enabled, wait)
                .setValue("Abonent13!");
        sleep(2000);
        $("input[name='LoginInput.Password']").shouldBe(visible, wait).shouldBe(enabled, wait).pressEnter();
        attachScreenshot("Авторизация в корзине");
    }

    /** Жёлтая кнопка без проверки текста (mobile-hide / mobile-show), затем текст и иконка. */
    private void openCartLoginDialog() {
        Duration w = Duration.ofSeconds(5);
        List<Runnable> attempts = Arrays.asList(
                () -> $("div.v-enter-button-block div.v-btn-yellow").shouldBe(visible, w).click(),
                () -> $("div.v-btn-yellow").shouldBe(visible, w).click(),
                () -> $(byText("Войти или зарегистрироваться")).shouldBe(visible, w).click(),
                () -> $(byText("Вход или Регистрация")).shouldBe(visible, w).click(),
                () -> $("span.v-icon-user-14").shouldBe(visible, w).click()
        );
        Throwable last = null;
        for (Runnable attempt : attempts) {
            try {
                attempt.run();
                return;
            } catch (Throwable t) {
                last = t;
            }
        }
        throw new RuntimeException("Не найден элемент для открытия входа в корзине", last);
    }


    @Step("Авторизация в корзине")
    public void authInBag2() {
        $("span.v-icon-user-14").click();
        $("input[name='LoginInput.Email']").shouldBe(Condition.visible, Condition.enabled)
                .setValue("testfsJavaTest@yandex.ru");
        $("input[name='LoginInput.Password']").shouldBe(Condition.visible, Condition.enabled).setValue("Abonent13!");
        sleep(2000);
        $("input[name='LoginInput.Password']").shouldBe(Condition.visible, Condition.enabled).pressEnter();


        attachScreenshot("Авторизация в корзине");
    }

    @Step("Заполнение данных туриста")
    public void addTorristInfo() {
        $("input[id=place][name=place]").shouldBe(visible).setValue("на ОТМЕНУ Автотесты улица");
        sleep(1000);
        $("#lastName").shouldBe(visible, Duration.ofSeconds(5)).setValue("Петров");
        sleep(1000);
        $("#firstName").shouldBe(visible, Duration.ofSeconds(5)).setValue("Сергей");
        sleep(1000);
        $("#middleName").shouldBe(visible, Duration.ofSeconds(5)).setValue("Иванович");
        sleep(1000);
        $("#lastName").shouldBe(visible, Duration.ofSeconds(5)).setValue("Петров");
        $(byText("Номер документа")).parent().$("input").setValue("124416");
        $(byText("Cерия документа")).parent().$("input").setValue("1566");

        attachScreenshot("Заполнение данных туриста");
    }


    @Step("Заполнение данных туриста")
    public void addTorristInfo2() {
        $("#lastName").shouldBe(visible, Duration.ofSeconds(5)).setValue("Петров");
        sleep(1000);
        $("#firstName").shouldBe(visible, Duration.ofSeconds(5)).setValue("Сергей");
        sleep(1000);
        $("#middleName").shouldBe(visible, Duration.ofSeconds(5)).setValue("Иванович");
        sleep(1000);
        $("#lastName").shouldBe(visible, Duration.ofSeconds(5)).setValue("Петров");
        $(byText("Номер документа")).parent().$("input").setValue("124416");
        $(byText("Cерия документа")).parent().$("input").setValue("1566");

        attachScreenshot("Заполнение данных туриста");
    }

    @Step("Бронирование")
    public void booking() {
        $("div.theme-yellow-booking")
                .shouldHave(visible, Duration.ofSeconds(10))
                .click();
        attachScreenshot("Бронирование");
    }


    public void closeBannerIfPresent() {
        boolean anyBannerClosed = false;
        long endTime = System.currentTimeMillis() + 10_000; // максимум 10 секунд

        while (System.currentTimeMillis() < endTime) {
            try {
                // 1️⃣ Закрываем баннер внутри iframe Flocktory
                SelenideElement flocktoryIframe = $("iframe.flocktory-widget__iframe");
                if (flocktoryIframe.exists()) {
                    switchTo().frame(flocktoryIframe);
                    SelenideElement closeBtn = $("button.close[title='Закрыть']");
                    if (closeBtn.exists() && closeBtn.isDisplayed()) {
                        closeBtn.click();
                        anyBannerClosed = true;
                        System.out.println("Flocktory баннер закрыт");
                    }
                    switchTo().defaultContent();
                }

                // 2️⃣ Закрываем Popmechanic баннер через JS (чтобы избежать перекрытия)
                SelenideElement popBanner = $("div.popmechanic-close");
                if (popBanner.exists() && popBanner.isDisplayed()) {
                    executeJavaScript("arguments[0].click();", popBanner);
                    anyBannerClosed = true;
                    System.out.println("Popmechanic баннер закрыт через JS");
                }

                // Если ничего больше нет — выходим из цикла
                if (!flocktoryIframe.exists() && (!popBanner.exists() || !popBanner.isDisplayed())) {
                    break;
                }

                Thread.sleep(500); // ждем чуть-чуть перед следующей проверкой

            } catch (Exception e) {
                switchTo().defaultContent(); // на всякий случай
            }
        }

        if (!anyBannerClosed) {
            System.out.println("Баннеры не появились, продолжаем тест");
        }
    }


    public void closeAllBanners() {
        boolean anyBannerClosed = false;

        // 1️⃣ Попытка закрыть Flocktory баннер внутри iframe
        try {
            SelenideElement iframe = $("iframe.flocktory-widget__iframe");
            if (iframe.exists()) {
                switchTo().frame(iframe);
                SelenideElement closeBtn = $("button.close[title='Закрыть']");
                if (closeBtn.exists() && closeBtn.isDisplayed()) {
                    executeJavaScript("arguments[0].click();", closeBtn); // JS-клик на случай перекрытия
                    System.out.println("Flocktory баннер закрыт");
                    anyBannerClosed = true;
                }
                switchTo().defaultContent();
            }
        } catch (Exception e) {
            switchTo().defaultContent();
        }

        // 2️⃣ Попытка закрыть Popmechanic баннер
        try {
            ElementsCollection popBanners = $$("div.popmechanic-close");
            for (SelenideElement banner : popBanners) {
                if (banner.isDisplayed()) {
                    executeJavaScript("arguments[0].click();", banner); // JS-клик для перекрытий
                    System.out.println("Popmechanic баннер закрыт");
                    anyBannerClosed = true;
                }
            }
        } catch (Exception ignored) {
        }

        if (!anyBannerClosed) {
            System.out.println("Баннеры не появились, продолжаем тест");
        }
    }


    // Экскурсии

   /* public void searchExcursions() {
        $("div[class=v-departure__pinput]").click();
        $$("[data-v-7cc930c8].v-departure__elem").findBy(Condition.text("Турция")).click();
    } */

    @Step("Выбор случайных дат в календаре экскурсии")
    public void selectRandomDateFromCalendarExc() {
        $$(".calendar__field")
                .findBy(Condition.text("Дата экскурсии"))
                .$(".calendar__field-button")
                .shouldBe(visible, Duration.ofSeconds(10)).click();
        System.out.println("Календарь открыт");
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        // $("[class=calendar-popup__arrow-right]").click();
        ElementsCollection dates = $$("div.calendar-popup span.calendar-popup__text");
        dates.get(new Random().nextInt(dates.size())).click();
        attachScreenshot("Выбор случайных дат в календаре");
    }

    public void searchExcursions() {
        $("div[class=v-departure__pinput]").shouldBe(Condition.visible, Duration.ofSeconds(15)).click();
        $$("[data-v-7cc930c8].v-departure__elem").findBy(Condition.text("Турция")).click();
        sleep(1000);
        $("[data-v-08a2bd6c].calendar__field-title").click();
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        //  $("[class=calendar-popup__arrow-right]").click();
        $(byText("2")).click();
        $(byText("10")).click();
        $("[data-v-4fdad086].v-tourists__pinput").click();
        $("[data-v-4fdad086].v-icon-minus_square").click();
        $("button.v-search-button").click();
        attachScreenshot("Поиск");
    }


    public void excursionsCards() {
        ElementsCollection cards_of_vidacha = $$("div.excursion-card__content").shouldHave(CollectionCondition.sizeGreaterThan(1));  // Ждём, пока появятся карточки
        cards_of_vidacha.get(1).$("button").click();
    }

    public void closingBanner() {
        if ($$("div.popmechanic-close").size() > 0) {
            $("div.popmechanic-close").click();
            System.out.println("Баннер закрыт");
        }
    }


    public void calendarDates() {
        $("div[data-v-26c18107].calendar__field-dates").shouldBe(Condition.visible, Duration.ofSeconds(10))
                .click();
        $$("[data-v-26c18107].calendar-popup__text").findBy(Condition.text("9")).shouldBe(Condition.visible, Duration.ofSeconds(10))
                .click();
    }

    public void addToBag() {
        $("button[class=excursion-modal-main__buttons-btn]").shouldHave(Condition.visible).click();
    }




    //Выбор Турция - Алания

    @Step("Поиск")
    public void searchHotelServices() {
        $$("div.v-departure__main").get(0).click();
        $$("div.v-departure__body .v-departure__elem").findBy(Condition.text("Египет")).click();
        sleep(3000);
        $$("div.v-departure__main").get(1).click();
        $$("div.v-departure__body .v-departure__elem")
                .findBy(Condition.text("Шарм-эль-Шейх"))
                .shouldBe(visible)
                .click();
        attachScreenshot("Поиск");
    }




    @Step("Поиск")
    public void searchYachtServices() {
        $$("div.v-departure__main").get(0).click();
        $$("div.v-departure__body .v-departure__elem").findBy(Condition.text("Египет")).click();
        sleep(3000);
        $$("div.v-departure__main").get(1).click();
        $$("div.v-departure__body .v-departure__elem")
                .findBy(Condition.text("Шарм-эль-Шейх"))
                .shouldBe(visible)
                .click();
        attachScreenshot("Поиск");
    }



         @Step("Поиск Яхт")
        public void searchYacht () {
            $$("div.v-departure__main").get(0).click();
            $$("div.v-departure__body .v-departure__elem").findBy(Condition.text("Египет")).click();
            sleep(3000);
            $$("div.v-departure__main").get(1).click();
            $$("div.v-departure__body .v-departure__elem")
                    .findBy(Condition.text("Анталья"))
                    .shouldBe(visible)
                    .click();
            attachScreenshot("Поиск");

    }



    @Step("Выбор случчайных дат в календаре")
    public void selectRandomDateFromCalendar() {
        $$(".calendar__field")
                .findBy(Condition.text("Дата"))
                .$(".calendar__field-button")
                .shouldBe(visible, Duration.ofSeconds(10)).click();
        System.out.println("Календарь открыт");
        $("[class=calendar-popup__arrow-right]").click();
      //  $("[class=calendar-popup__arrow-right]").click();
        // $("[class=calendar-popup__arrow-right]").click();
        ElementsCollection dates = $$("div.calendar-popup span.calendar-popup__text");
        dates.get(new Random().nextInt(dates.size())).click();
        attachScreenshot("Выбор случайных дат в календаре");
    }



    @Step("Выбор случчайных дат в календаре")
    public void selectRandomDateFromCalendarYacht() {
        $$(".calendar__field")
                .findBy(Condition.text("Дата"))
                .$(".calendar__field-button")
                .shouldBe(visible, Duration.ofSeconds(10)).click();
        System.out.println("Календарь открыт");
        $$("span.calendar-popup__text").findBy(Condition.text("31")).click();

    }



    @Step("Выбор случайной даты в календаре Яхты")
    public void selectDateFromCalendarYacht() {
$("div[.calendar__field-dates]").click();
        attachScreenshot("Выбор случайной даты в календаре");

    }


    public void chooseRandomResultCard() {
        ElementsCollection hotelServiceCards = $$("button.excursion-card__content-btn");
        hotelServiceCards.get(new Random().nextInt(hotelServiceCards.size())).click();
    }
    @Step("Выбор случайной карточки")
    public void chooseRandomResultCard2() {
        ElementsCollection hotelServiceCards = $$("button.excursion-card__content-btn")
                .shouldBe(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(10));

        int randomIndex = new Random().nextInt(hotelServiceCards.size());
        hotelServiceCards.get(randomIndex).click();
        System.out.println("Клик по случайной карточке #" + randomIndex);
        attachScreenshot("Выбор случайной карточки");
    }


    public void closeBannerVarvara() {
        ElementsCollection banners = $$("button[data-fl-close]");
        if (!banners.isEmpty() && banners.first().is(visible)) {
            banners.first().click();
        }
    }

    public void closeBannerVarvara2() {
        if ($$("button[data-fl-close]").size() > 0) {
            $("button[data-fl-close]").click();
            System.out.println("Баннер закрыт");
        } else {
            System.out.println("Баннер не появился");
        }
    }


    public void closeBanner() {
        if ($$("div.popmechanic-close").size() > 0) {
            $("div.popmechanic-close").click();
            System.out.println("Баннер закрыт");
        }
    }

    @Step("Выбору случайной даты в календаре")
    public void selectFirstAvailableDateFromCardCalendar() {
        $("div[searchaffiliation=tourSearch]").click();
        $$("div.calendar-popup__cell-case")
                .exclude(Condition.cssClass("calendar-popup__cell-gray")) // убрали серые
                .first() // берём первый из оставшихся
                .click();
        $("button[class=excursion-modal-main__buttons-btn]").click();
    }

    public void telegramSend(String logicalTestName) {
        String bookingText = $("h4.bookingPay__header-text")
                .shouldBe(Condition.exist, Duration.ofSeconds(20))
                .shouldBe(Condition.visible, Duration.ofSeconds(10))
                .getText();
        String bookingNumber = bookingText.replaceAll("\\D+", "");
        System.out.println("Номер бронирования: " + bookingNumber);

        // Записываем в файл вместо отправки в телеграм
        utils.BookingAggregator.append(logicalTestName, bookingNumber);
    }


    public void debugBanners() {
        System.out.println("=== Проверяем наличие баннеров ===");
        System.out.println("Iframe flocktory: " + $(By.cssSelector("iframe.flocktory-widget__iframe")).exists());
        System.out.println("Popmechanic: " + $$("div.popmechanic-close").size());
        System.out.println("Button.close: " + $$("button.close").size());
        System.out.println("div.close: " + $$("div.close").size());
    }


    // Услуги в Аэропорту

@Step("Выбор случайной даты в календаре")
    public void selectRandomDateFromCalendarAirport() {
        $$(".calendar__field")
                .findBy(Condition.text("Даты поездки"))
                .$(".calendar__field-button")
                .shouldBe(visible, Duration.ofSeconds(10)).click();
        System.out.println("Календарь открыт");
        $("[class=calendar-popup__arrow-right]").click();
        $("[class=calendar-popup__arrow-right]").click();
        // $("[class=calendar-popup__arrow-right]").click();
        ElementsCollection dates = $$("div.calendar-popup span.calendar-popup__text");
        dates.get(new Random().nextInt(dates.size())).click();
        attachScreenshot("Выбор случайной даты в календаре");
    }

    @Step("Переход на страницу оплаты выполнен")
    public void oplata() {
        $(byText("Оплатить")).click();
    }

    public void chooseRandomResultCard3() {
        // Ждем, пока хотя бы одна карточка появится и будет видима
        ElementsCollection hotelServiceCards = $$("button.excursion-card__content-btn")
                .filter(Condition.visible)
                .shouldHave(CollectionCondition.sizeGreaterThan(0), Duration.ofSeconds(10));

        // Выбираем случайную видимую карточку
        SelenideElement randomCard = hotelServiceCards.get(new Random().nextInt(hotelServiceCards.size()));

        // Прокручиваем до элемента, чтобы клик точно сработал
        randomCard.scrollIntoView(true);

        // Кликаем через actions на случай перекрытия
        actions().moveToElement(randomCard).click().perform();

        System.out.println("Выбрана случайная карточка услуги");
    }


    @Attachment(value = "{name}", type = "image/png")
    public byte[] attachScreenshot(String name) {
        return ((TakesScreenshot) getWebDriver()).getScreenshotAs(OutputType.BYTES);
    }


    //Сертификаты

    public void telegramSendCertificates() {
        String bookingText = $("h4.bookingPay__header-text")
                .shouldBe(Condition.exist, Duration.ofSeconds(20))
                .shouldBe(Condition.visible, Duration.ofSeconds(10))
                .getText();
        String bookingNumber = bookingText.replaceAll("\\D+", "");
        System.out.println("Номер бронирования: " + bookingNumber);

        String message = """
Бронирование Сертификата выполнено успешно!
1. Переход на страницу сертификатов выполнен
2. Данные отправителя/получателя заполнены
3. Сертификат добавлен в корзину
4. Авторизация в корзине выполнена
5. Данные по туристу заполнены
6. Номер бронирования: %s
""".formatted(bookingNumber);

        try {
            File screenshotFile = Screenshots.takeScreenShotAsFile();
            byte[] screenshot = Files.readAllBytes(screenshotFile.toPath());
            TelegramBotSender.sendMessageWithScreenshot(message, screenshot);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @Step("Заполнение данных туриста")
    public void addToristinfoCertificates() {
        $("#lastName").shouldBe(Condition.visible, Duration.ofSeconds(5)).setValue("Петров");
        sleep(1000);
        $("#firstName").shouldBe(Condition.visible, Duration.ofSeconds(5)).setValue("Сергей");
        sleep(1000);
        $("#middleName").shouldBe(Condition.visible, Duration.ofSeconds(5)).setValue("Иванович");
        sleep(1000);
        $("#lastName").shouldBe(Condition.visible, Duration.ofSeconds(5)).setValue("Петров");
        $(byText("Номер документа")).parent().$("input").setValue("124416");
        $(byText("Cерия документа")).parent().$("input").setValue("1566");
        attachScreenshot("Заполнение данных туриста");
    }

    public void bookingCertificates() {

        // ищем все кнопки с нужным классом
        SelenideElement button = $$("div.theme-yellow-booking")
                .find(visible); // берём только видимую

        // скроллим к кнопке на случай, если она не в области видимости
        button.scrollIntoView("{behavior: 'instant', block: 'center', inline: 'center'}");

        // проверяем, что кнопка активна
        button.shouldBe(enabled);

        // клик через JS — гарантирует срабатывание даже на div
        executeJavaScript("arguments[0].click();", button);

        // небольшая пауза для загрузки следующего шага (опционально)
        sleep(500); // 0.5 сек

    }



}
