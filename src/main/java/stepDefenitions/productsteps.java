package stepDefenitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.loginpage;
import pages.productpage;

import java.io.IOException;

public class productsteps {

    @Given("on my cart page by login successfully with {} and {}")
    public void onMyCartPageByLoginSuccessfullyWithAnd(String username, String password) throws IOException, InterruptedException {
        loginpage.setup();
        loginpage.logintest(username,password);
    }

    @When("selecting product and adding to cart")
    public void selectingProductAndAddingToCart() {
        productpage.products();
    }

    @Then("selected  to cart page")
    public void selectedToCartPage() throws InterruptedException {
        productpage.cart();
    }


}
