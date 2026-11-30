package stepDefenitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.loginpage;

import java.io.IOException;

public class loginsteps {
    @Given("in my login page")
    public void inMyLoginPage() throws IOException {
        loginpage.setup();
    }


    @When("login validation with username {} and password {}")
    public void loginValidationWithUsernameAndPassword(String username, String password) throws InterruptedException {
        loginpage.logintest(username,password);
    }


    @Then("should be logged in successfully or unsuccessfully")
    public void shouldBeLoggedInSuccessfullyOrUnsuccessfully() {
        loginpage.productpage();
    }
}
