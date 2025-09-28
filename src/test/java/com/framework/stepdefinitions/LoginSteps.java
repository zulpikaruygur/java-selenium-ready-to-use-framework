package com.framework.stepdefinitions;

import com.framework.pages.LoginPage;
import com.framework.utils.driver.Driver;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("I am on the login page")
    public void i_am_on_the_login_page() {
        Driver.getDriver().get("http://the-internet.herokuapp.com/login");
    }

    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        // In a real scenario, you would assert something more meaningful
        // For example, checking if a logout button is visible.
        Assert.assertTrue(Driver.getDriver().getCurrentUrl().contains("secure"));
    }

    @After
    public void tearDown() {
        Driver.closeDriver();
    }
}
