package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.*;
import pages.*;
import org.testng.Assert;

public class Steps extends BaseTest {

    HomePage home;
    ResultsPage results;
    CartPage cart;

    @Given("user is on homepage")
    public void open() {
        setUp();
        home = new HomePage(driver);
    }

    @When("user searches iphone")
    public void search() {
        home.search("iPhone");
        results = new ResultsPage(driver);
    }

    @Then("results should appear")
    public void validate() {
        Assert.assertTrue(results.isDisplayed());
    }

    @When("user adds product to cart")
    public void add() {
        cart = new CartPage(driver);
        cart.selectFirstProduct();
        cart.clickAddToCart();
    }

    @Then("cart should update")
    public void cartValidate() {
        Assert.assertTrue(cart.getCartCount() >= 1);
        tearDown();
    }
}