package com.example.tests.web.tests;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.example.tests.common.Config;
import com.example.tests.common.WebDriverFactory;

public abstract class BaseWebTest {

    protected WebDriver driver;
    protected String baseUrl;

@BeforeClass(alwaysRun = true)
public void setUp() {
    driver = WebDriverFactory.createWebDriver();
    
    String urlFromConfig = Config.get("web.baseUrl");
    if (urlFromConfig != null && !urlFromConfig.isBlank()) {
        baseUrl = urlFromConfig.trim();
    } else {
        baseUrl = "https://books.toscrape.com/";
    }
    
    // Защита от случайного мусора
    if (baseUrl.contains("web.baseUrl=")) {
        baseUrl = baseUrl.substring(baseUrl.indexOf("=") + 1).trim();
    }
    
    System.out.println("Final baseUrl: " + baseUrl);
}

    @AfterClass(alwaysRun = true)
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}

