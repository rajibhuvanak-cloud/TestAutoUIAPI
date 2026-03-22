package com.example.bdd;

import com.example.pages.UIAutoPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class UIAutoSteps {
    private WebDriver driver;
    private UIAutoPage loginPage;
    private String flashMessage;

    @Given("I am on the login page {string}")
    public void i_am_on_the_login_page(String url) {
        driver = new ChromeDriver();
        driver.get(url);
        loginPage = new UIAutoPage(driver);
    }


    @When("I enter username {string} and password {string}")
    public void i_enter_username_and_password(String username, String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @And("I click the login button")
    public void i_click_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("I should see a success message")
    public void i_should_see_a_success_message() {
        flashMessage = loginPage.getFlashMessage();
        assertTrue(flashMessage.contains("You logged into a secure area!"));
        driver.quit();
    }
}
