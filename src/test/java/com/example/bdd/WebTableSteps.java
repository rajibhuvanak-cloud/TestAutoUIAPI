package com.example.bdd;

import com.example.pages.WebTablePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WebTableSteps {
    private WebDriver driver;
    private WebTablePage webTablePage;

    @Given("I am on the web tables page {string}")
    public void i_am_on_the_web_tables_page(String url) {
        driver = new ChromeDriver();
        driver.get(url);
        webTablePage = new WebTablePage(driver);
    }

    @When("I search for a person with first name {string}")
    public void i_search_for_a_person_with_first_name(String firstName) {
        webTablePage.searchByFirstName(firstName);
    }

    @Then("I should see a row with last name {string} and age {string}")
    public void i_should_see_a_row_with_last_name_and_age(String lastName, String age) {
        assertTrue(webTablePage.isRowPresent(lastName, age));
        driver.quit();
    }
}
