package com.example.pages;

import com.example.util.SeleniumUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.util.List;

public class WebTablePage {
    private WebDriver driver;
    private By searchBox = By.id("searchBox");
    private By tableRows = By.cssSelector(".rt-tbody .rt-tr-group");

    public WebTablePage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchByFirstName(String firstName) {
        SeleniumUtils.enterText(driver, searchBox, firstName);
    }

    public boolean isRowPresent(String lastName, String age) {
        List<WebElement> rows = driver.findElements(tableRows);
        for (WebElement row : rows) {
            String rowText = row.getText();
            if (rowText.contains(lastName) && rowText.contains(age)) {
                return true;
            }
        }
        return false;
    }
}
