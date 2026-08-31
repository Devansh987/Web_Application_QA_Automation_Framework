package com.swaglabs.automation.pages;

import com.swaglabs.automation.base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckoutStepOnePage extends BasePage {

    private final By firstNameField = By.id("first-name");
    private final By lastNameField = By.id("last-name");
    private final By postalCodeField = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By cancelButton = By.id("cancel");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    public CheckoutStepOnePage(WebDriver driver) {
        super(driver);
    }

    public void fillInformation(String firstName, String lastName, String postalCode) {
        try {
            Thread.sleep(1000); // Allow React component to fully render and bind event listeners
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        type(postalCodeField, postalCode);
    }

    public void clickContinue() {
        for (int i = 0; i < 3; i++) {
            try {
                WebElement element = driver.findElement(continueButton);
                if (i == 0) {
                    element.click();
                } else {
                    ((org.openqa.selenium.JavascriptExecutor) driver)
                        .executeScript("arguments[0].click();", element);
                }
                com.swaglabs.automation.utils.WaitUtil tempWait = new com.swaglabs.automation.utils.WaitUtil(driver, 1);
                if (tempWait.waitForVisibility(errorMessage) != null) {
                    return;
                }
            } catch (Exception e) {
                // Ignore and retry
            }
        }
        click(continueButton);
    }

    public void clickContinueNavigate() {
        clickNavigate(continueButton, "step-two");
    }

    public void clickCancel() {
        clickNavigate(cancelButton, "cart");
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isErrorDisplayed() {
        return isDisplayed(errorMessage);
    }
}
