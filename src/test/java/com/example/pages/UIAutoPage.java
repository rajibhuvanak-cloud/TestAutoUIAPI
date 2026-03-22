package com.example.pages;

import com.example.util.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class UIAutoPage {
    private WebDriver driver;
    private By usernameField = By.id("username");
    private By passwordField = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By flashMessage = By.id("flash");

    public UIAutoPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterUsername(String username) {
        SeleniumUtils.enterText(driver, usernameField, username);
    }

    public void enterPassword(String password) {
        SeleniumUtils.enterText(driver, passwordField, password);
    }

    public void clickLogin() {
        SeleniumUtils.clickElement(driver, loginButton);
    }

    public String getFlashMessage() {
        return SeleniumUtils.getElementText(driver, flashMessage);
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
