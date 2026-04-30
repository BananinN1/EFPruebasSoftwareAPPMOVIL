package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class ProfileScreen {

    public static final Target PROFILE_MENU = Target
            .the("profile menu")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View" +
                            "/android.view.View/android.view.View/android.view.View[6]" +
                            "/android.view.View/android.view.View[4]/android.view.View[2]"
            ));

    public static final Target LOGOUT_BUTTON = Target
            .the("logout button")
            .located(AppiumBy.xpath(
                    "//androidx.compose.ui.platform.ComposeView/android.view.View" +
                            "/android.view.View/android.view.View/android.view.View[2]" +
                            "/android.view.View[2]/android.widget.Button"
            ));

    public static final Target CONFIRM_LOGOUT_BUTTON = Target
            .the("confirm logout button")
            .located(AppiumBy.xpath(
                    "//android.view.ViewGroup/android.view.View/android.view.View" +
                            "/android.view.View/android.view.View/android.view.View[2]" +
                            "/android.widget.Button"
            ));
}