package edu.pe.cibertec.shooping.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class CatalogScreen {

    public static final Target SEARCH_FIELD = Target
            .the("search field")
            .located(AppiumBy.xpath("//android.widget.EditText"));

    public static final Target SEARCH_BUTTON = Target
            .the("search button")
            .located(AppiumBy.xpath("//android.view.View[@content-desc=\"Buscar\"]"));

    public static final Target SEARCH_PLACEHOLDER = Target
            .the("search placeholder")
            .located(AppiumBy.xpath("//android.widget.TextView[@text=\"Buscar productos...\"]"));

    public static Target categoryFilter(String category) {
        return Target
                .the(category + " category filter")
                .located(AppiumBy.xpath(
                        "//android.widget.TextView[@text='" + category + "']"
                ));
    }

    public static Target productByName(String productName) {
        return Target
                .the("Product: " + productName)
                .located(AppiumBy.xpath(
                        "//android.widget.TextView[@text='" + productName + "']"
                ));
    }

    public static Target productsByCategory(String category) {
        return Target
                .the("Products in category: " + category)
                .located(AppiumBy.xpath(
                        "//android.widget.TextView[@text='" + category + "']"
                ));
    }
}