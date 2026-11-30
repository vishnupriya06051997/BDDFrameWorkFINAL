package stepDefenitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.cartpage;
import pages.loginpage;
import pages.productpage;

import java.io.IOException;

public class cartsteps {
//Scenario: remove a product from listed products
    @Given("user should be  navigate successfully to cart page with {string} and {string}")
    public void userShouldBeNavigateSuccessfullyToCartPageWithAnd(String username, String password) throws IOException, InterruptedException {
        loginpage.setup();
        loginpage.logintest(username, password);
        productpage.products();
        productpage.cart();
    }

    @When("remove product from cart page")
    public void removeProductFromCartPage() {
        cartpage.removeproduct();


    }


    @Then("should be removed successfully and user should go back to product page while clicking continue shopping")
    public void shouldBeRemovedSuccessfullyAndUserShouldGoBackToProductPageWhileClickingContinueShopping() {
        cartpage.continueshopping();
    }


    // Scenario: checkout navigation

    @Given("the user should be  navigate successfully to cart page with {string} and {string}")
    public void theUserShouldBeNavigateSuccessfullyToCartPageWithAnd(String username, String password) throws IOException, InterruptedException
    {
        loginpage.setup();
        loginpage.logintest(username, password);
        productpage.products();
        productpage.cart();

    }

    @When("user clicks checkout with firstname {string} lastname {string} postalcode {string}")
    public void userClicksCheckoutWithFirstnameLastnamePostalcode(String firstname, String lastname, String postalcode) throws InterruptedException {
        cartpage.checkout(firstname,lastname,postalcode);
    }

    @Then("user should navigate checkout and information should be displayed successfully")
    public void userShouldNavigateCheckoutAndInformationShouldBeDisplayedSuccessfully() {

    }


}
