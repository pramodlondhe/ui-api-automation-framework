package com.fact.base;

import com.fact.config.ConfigLoader;
import com.fact.driver.DriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.By;

import java.time.Duration;

/**
 * BaseUI provides reusable WebDriver methods for UI automation.
 * All step definition classes requiring a browser can extend this class.
 */
public class BaseUI {
    protected final ConfigLoader config;
    protected final TestContext context;
    protected WebDriver driver;

    protected BaseUI(TestContext context, ConfigLoader config) {
        this.context = context;
        this.config = config;
        this.driver = context.getDriver(); // may be null initially
    }

    /**
     * Lazily initializes the WebDriver if not already created.
     * Driver is stored in TestContext for scenario-scoped reuse.
     */
    protected void initDriver() {
        if (this.driver == null) {
            this.driver = DriverManager.getDriver(context);
            context.setDriver(this.driver);
            navigateTo(config.get("base.url"));
        }
    }


    /**
     * Quit the browser if driver exists.
     * Resets driver reference in both BaseUI and TestContext.
     */
    protected void quitDriver() {
        if (driver != null) {
            DriverManager.quitDriver(context);
            driver = null;
            context.setDriver(null);
        }
    }

    /**
     * Returns the current WebDriver instance.
     * Initializes driver if not yet created.
     *
     * @return WebDriver instance
     */
    protected WebDriver getDriver() {
        initDriver();
        return driver;
    }

    /**
     * Returns a WebDriverWait with default timeout of 30 seconds.
     *
     * @return WebDriverWait
     */
    protected WebDriverWait getWait() {
        initDriver();
        return new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    /**
     * Waits for an element to be visible on the page.
     *
     * @param locator By locator of the element
     */
    protected void waitForElementVisible(By locator) {
        getWait().until(driver -> driver.findElement(locator).isDisplayed());
    }

    protected void click(By locator) {
        waitForElementVisible(locator);
        driver.findElement(locator).click();
    }

    protected void type(By locator, String text) {
        waitForElementVisible(locator);
        driver.findElement(locator).clear();
        driver.findElement(locator).sendKeys(text);
    }

    protected String getText(By locator) {
        waitForElementVisible(locator);
        return driver.findElement(locator).getText();
    }

    protected void selectByVisibleText(By locator, String visibleText) {
        waitForElementVisible(locator);
        new org.openqa.selenium.support.ui.Select(driver.findElement(locator)).selectByVisibleText(visibleText);
    }

    protected void waitForElementClickable(By locator) {
        getWait().until(driver -> driver.findElement(locator).isEnabled() && driver.findElement(locator).isDisplayed());
    }

    protected void waitForTextToBePresent(By locator, String text) {
        getWait().until(driver -> driver.findElement(locator).getText().contains(text));
    }

    protected void navigateTo(String url) {
        initDriver();
        driver.get(url);
    }

    protected void refreshPage() {
        driver.navigate().refresh();
    }

    protected void back() {
        driver.navigate().back();
    }

    protected void forward() {
        driver.navigate().forward();
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }

    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    protected void maximizeWindow() {
        driver.manage().window().maximize();
    }

    protected void deleteAllCookies() {
        driver.manage().deleteAllCookies();
    }

    protected boolean isElementVisible(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean isElementEnabled(By locator) {
        try {
            return driver.findElement(locator).isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    protected void hoverOverElement(By locator) {
        org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.moveToElement(driver.findElement(locator)).perform();
    }

    protected void dragAndDrop(By sourceLocator, By targetLocator) {
        org.openqa.selenium.interactions.Actions actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.dragAndDrop(driver.findElement(sourceLocator), driver.findElement(targetLocator)).perform();
    }

}