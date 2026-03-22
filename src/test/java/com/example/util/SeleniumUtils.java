package com.example.util;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SeleniumUtils {
    private static final int DEFAULT_WAIT_SECONDS = 10;

    public static WebElement waitForElementVisible(WebDriver driver, By locator) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(DEFAULT_WAIT_SECONDS));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static void enterText(WebDriver driver, By locator, String text) {
        WebElement element = waitForElementVisible(driver, locator);
        element.clear();
        element.sendKeys(text);
    }

    public static void clickElement(WebDriver driver, By locator) {
        WebElement element = waitForElementVisible(driver, locator);
        element.click();
    }

    public static String getElementText(WebDriver driver, By locator) {
        WebElement element = waitForElementVisible(driver, locator);
        return element.getText();
    }
}
