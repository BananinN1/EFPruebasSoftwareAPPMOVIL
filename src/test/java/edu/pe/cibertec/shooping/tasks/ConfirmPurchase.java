package edu.pe.cibertec.shooping.tasks;

import edu.pe.cibertec.shooping.ui.CheckoutScreen;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.Map;

public class ConfirmPurchase implements Task {

    public static ConfirmPurchase now() {
        return new ConfirmPurchase();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        AndroidDriver driver = (AndroidDriver) BrowseTheWeb.as(actor).getDriver();

        WebElement scrollView = driver.findElement(
                AppiumBy.xpath("//android.widget.ScrollView")
        );

        driver.executeScript("mobile: scrollGesture", Map.of(
                "elementId", ((RemoteWebElement) scrollView).getId(),
                "direction", "down",
                "percent", 0.8
        ));

        actor.attemptsTo(
                Click.on(CheckoutScreen.CONFIRM_ORDER_TEXT_BUTTON)
        );

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}