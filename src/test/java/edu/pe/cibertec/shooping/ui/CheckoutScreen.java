package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

import java.time.Duration;

public class CheckoutScreen {

    public static final Target ADD_TO_CART_BUTTON = Target
            .the("add to cart button")
            .located(AppiumBy.xpath(
                    "(//android.view.View[@content-desc=\"Agregar al carrito\"])[1]"
            ));

    public static final Target CART_ICON = Target
            .the("cart icon")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View" +
                            "/android.view.View/android.view.View/android.view.View[6]" +
                            "/android.view.View/android.view.View[3]/android.view.View[2]"
            ));

    public static final Target PROCEED_TO_CHECKOUT_BUTTON = Target
            .the("proceed to checkout button")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View" +
                            "/android.view.View/android.view.View/android.view.View[4]" +
                            "/android.widget.Button"
            ));

    public static final Target PAYMENT_OPTION = Target
            .the("payment option - contraentrega")
            .located(AppiumBy.xpath(
                    "//android.widget.ScrollView/android.view.View[2]" +
                            "/android.view.View[3]/android.widget.RadioButton"
            ));

    public static final Target CONFIRM_PAYMENT_BUTTON = Target
            .the("confirm payment button")
            .located(AppiumBy.xpath(
                    "//android.widget.ScrollView/android.view.View[3]/android.widget.Button"
            ));

    public static final Target CONFIRM_ORDER_BUTTON = Target
            .the("confirm order button")
            .located(AppiumBy.xpath(
                    "//android.widget.ScrollView/android.view.View[4]/android.widget.Button"
            ));

    public static final Target CONFIRM_ORDER_TEXT_BUTTON = Target
            .the("confirm order text button")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text=\"Confirmar Compra\"] | " +
                            "//android.widget.Button[@content-desc=\"Confirmar Compra\"]"
            ));

    public static final Target ORDER_CONFIRMED_TEXT = Target
            .the("order confirmed text")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text=\"¡Pedido Confirmado!\"]"
            ))
            .waitingForNoMoreThan(Duration.ofSeconds(10));

    public static final Target BACK_TO_HOME_BUTTON = Target
            .the("back to home button")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View" +
                            "/android.view.View/android.view.View[2]/android.widget.Button"
            ));

    public static final Target EMPTY_CART_TEXT = Target
            .the("empty cart text")
            .located(AppiumBy.xpath(
                    "//android.widget.TextView[@text=\"Tu carrito está vacío\"]"
            ));


}