package com.swaglabs.automation.base;

import com.swaglabs.automation.config.ConfigReader;
import com.swaglabs.automation.utils.WaitUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public abstract class BasePage {
    protected WebDriver driver;
    protected WaitUtil waitUtil;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.waitUtil = new WaitUtil(driver, ConfigReader.getTimeout());
    }

    protected void click(By locator) {
        waitUtil.waitForClickability(locator).click();
    }

    protected void clickNavigate(By locator, String expectedUrlPart) {
        waitUtil.waitForClickability(locator);
        for (int i = 0; i < 3; i++) {
            try {
                WebElement element = driver.findElement(locator);
                if (i == 0) {
                    element.click();
                } else {
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", element);
                }
                WaitUtil tempWait = new WaitUtil(driver, 2);
                if (tempWait.waitForUrlContains(expectedUrlPart)) {
                    try {
                        Thread.sleep(500); // Wait for page transition and scripts to settle
                    } catch (InterruptedException ex) {
                        Thread.currentThread().interrupt();
                    }
                    return;
                }
            } catch (Exception e) {
                // Ignore and retry
            }
        }
        click(locator);
        waitUtil.waitForUrlContains(expectedUrlPart);
        try {
            Thread.sleep(500);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    protected void type(By locator, String text) {
        WebElement element = waitUtil.waitForClickability(locator);
        for (int i = 0; i < 3; i++) {
            try {
                element.click();
                element.clear();
                if (text.isEmpty()) {
                    String currentValue = (String) ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("return arguments[0].value;", element);
                    if (currentValue.isEmpty()) {
                        return;
                    }
                } else {
                    if (i == 0) {
                        element.sendKeys(text);
                    } else {
                        // Advanced JS fallback for React SPA controlled inputs
                        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript(
                            "var val = arguments[1];" +
                            "var input = arguments[0];" +
                            "var lastValue = input.value;" +
                            "input.value = val;" +
                            "var event = new Event('input', { bubbles: true });" +
                            "var tracker = input._valueTracker;" +
                            "if (tracker) { tracker.setValue(lastValue); }" +
                            "input.dispatchEvent(event);" +
                            "var changeEvent = new Event('change', { bubbles: true });" +
                            "input.dispatchEvent(changeEvent);", element, text);
                    }
                    String currentValue = (String) ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("return arguments[0].value;", element);
                    if (currentValue.equals(text)) {
                        return;
                    }
                }
            } catch (Exception e) {
                // Ignore and retry
            }
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        String finalValue = (String) ((org.openqa.selenium.JavascriptExecutor) driver)
            .executeScript("return arguments[0].value;", element);
        System.out.println("DEBUG: Locator failed: " + locator);
        System.out.println("DEBUG: Element HTML: " + element.getAttribute("outerHTML"));
        throw new RuntimeException("Typing verification failed for locator: " + locator 
            + ". Expected: '" + text + "', but got: '" + finalValue + "'");
    }

    protected String getText(By locator) {
        return waitUtil.waitForVisibility(locator).getText();
    }

    protected boolean isDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected List<WebElement> getElements(By locator) {
        return driver.findElements(locator);
    }

    protected void selectByValue(By locator, String value) {
        WebElement element = waitUtil.waitForVisibility(locator);
        Select select = new Select(element);
        select.selectByValue(value);
    }

    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
