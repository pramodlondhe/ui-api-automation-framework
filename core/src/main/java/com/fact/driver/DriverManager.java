package com.fact.driver;

import com.fact.base.TestContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public final class DriverManager {

    private DriverManager() {
        // prevent instantiation
    }

    public static WebDriver getDriver(TestContext context) {
        if (context.getDriver() == null) {
            context.setDriver(createDriver());
        }
        return context.getDriver();
    }

    private static WebDriver createDriver() {
        ChromeOptions options = new ChromeOptions();
        // Initialize WebDriver (e.g., ChromeDriver) here with options
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        return driver;
    }

    public static void quitDriver(TestContext context) {
        WebDriver driver = context.getDriver();
        if (driver != null) {
            driver.quit();
            context.setDriver(null);
        }
    }
}

