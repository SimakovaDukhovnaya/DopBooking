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
import org.openqa.selenium.WebDriverException;
//import pages.TelegramBotSender;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverRunner.getWebDriver;



public class AllPages {



    // Экскурсии

    public void searchExcursions(){
        $("div[class=v-departure__pinput]").click();
        $$("[data-v-7cc930c8].v-departure__elem").findBy(Condition.text("Турция")).click();
    }


    // Услуги в отели

    public void searchHotelServices(){

        $$("div.v-departure__main").get(0).click();
        $$("div.v-departure__body .v-departure__elem").findBy(Condition.text("Турция")).click();
        sleep(3000);
        $$("div.v-departure__main").get(1).click();


    }




}
