package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.ConfirmLogout;
import edu.pe.cibertec.shooping.tasks.Logout;
import edu.pe.cibertec.shooping.tasks.NavigateToProfile;
import edu.pe.cibertec.shooping.ui.LoginScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class LogoutSteps {

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    @When("{word} navigates to her profile")
    public void navigatesToProfile(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(NavigateToProfile.now());
    }

    @And("{word} taps logout")
    public void tapsLogout(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(Logout.now());
    }

    @And("{word} confirms logout")
    public void confirmsLogout(String actor) {
        OnStage.theActorCalled(actor)
                .attemptsTo(ConfirmLogout.now());
    }

    @Then("{word} should see the login screen")
    public void shouldSeeLoginScreen(String actor) {
        OnStage.theActorCalled(actor)
                .should(seeThat(
                        Visibility.of(LoginScreen.EMAIL_FIELD).asBoolean(),
                        equalTo(true)
                ));
    }
}