package com.example.tests.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Article screen in the Wikipedia app.
 */
public class ArticleScreen {

    private final AppiumDriver driver;
    private final WebDriverWait wait;

    private final By articleTitle = AppiumBy.id("org.wikipedia:id/view_page_title_text");

    public ArticleScreen(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String getTitle() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(articleTitle));
        return title.getText().trim();
    }

    public boolean waitForElementWithText(String text) {
        By locator = AppiumBy.androidUIAutomator(
                "new UiScrollable(new UiSelector().scrollable(true)).scrollTextIntoView(\"" + text + "\")");
        try {
            WebElement el = driver.findElement(locator);
            return el.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
