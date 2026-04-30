package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.*;
import edu.pe.cibertec.shooping.ui.CheckoutScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CheckoutSteps {

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    @When("{word} adds a product to the cart")
    public void addsProductToCart(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(AddToCart.product());
    }

    @When("{word} navigates to the cart")
    public void navigatesToCart(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(NavigateToCart.now());
    }

    @When("{word} proceeds to checkout")
    public void proceedsToCheckout(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(ProceedToCheckout.now());
    }

    @And("{word} selects a payment option")
    public void selectsPaymentOption(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(SelectPaymentOption.now());
    }

    @And("{word} confirms the purchase")
    public void confirmsThePurchase(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(ConfirmPurchase.now());
    }

    @And("{word} confirms the purchase without selecting payment")
    public void confirmsPurchaseWithoutPayment(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(ConfirmPurchase.now());
    }

    @Then("{word} should see the order confirmed message")
    public void shouldSeeOrderConfirmed(String actor) {
        OnStage.theActorCalled(actor)
                .should(seeThat(
                        Visibility.of(CheckoutScreen.ORDER_CONFIRMED_TEXT).asBoolean(),
                        equalTo(true)
                ));
    }

    @Then("{word} should see the empty cart message")
    public void shouldSeeEmptyCartMessage(String actor) {
        OnStage.theActorCalled(actor)
                .should(seeThat(
                        Visibility.of(CheckoutScreen.EMPTY_CART_TEXT).asBoolean(),
                        equalTo(true)
                ));
    }

    @Then("{word} should not see the order confirmed message")
    public void shouldNotSeeOrderConfirmed(String actor) {
        OnStage.theActorCalled(actor)
                .should(seeThat(
                        Visibility.of(CheckoutScreen.ORDER_CONFIRMED_TEXT).asBoolean(),
                        equalTo(false)
                ));
    }
}