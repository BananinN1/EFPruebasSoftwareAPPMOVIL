package edu.pe.cibertec.shooping.steps;

import edu.pe.cibertec.shooping.tasks.FilterByCategory;
import edu.pe.cibertec.shooping.tasks.SearchProduct;
import edu.pe.cibertec.shooping.ui.CatalogScreen;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.questions.Visibility;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

public class CatalogSteps {

    @Before
    public void setUp() {
    }

    @After
    public void tearDown() {
    }

    @Then("{word} should see the products list")
    public void shouldSeeTheProductsList(String actor) {
        OnStage.theActorCalled(actor)
                .should(seeThat(
                        Visibility.of(CatalogScreen.SEARCH_PLACEHOLDER).asBoolean(),
                        equalTo(true)
                ));
    }

    @When("{word} searches for the product {string}")
    public void searchesForProduct(String actor, String productName) {
        OnStage.theActorCalled(actor)
                .attemptsTo(SearchProduct.withName(productName));
    }

    @When("{word} selects the {string} category filter")
    public void selectsTheCategoryFilter(String actor, String category) {
        OnStage.theActorCalled(actor)
                .attemptsTo(FilterByCategory.of(category));
    }

    @Then("{word} should see the product {string}")
    public void shouldSeeTheProduct(String actor, String productName) {
        OnStage.theActorCalled(actor)
                .should(seeThat(
                        Visibility.of(CatalogScreen.productByName(productName)).asBoolean(),
                        equalTo(true)
                ));
    }

    @Then("{word} should only see products from the {string} category")
    public void shouldOnlySeeProductsFromCategory(String actor, String category) {
        OnStage.theActorCalled(actor)
                .should(seeThat(
                        Visibility.of(CatalogScreen.productsByCategory(category)).asBoolean(),
                        equalTo(true)
                ));
    }
}