package com.qa.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Checkout step one: customer information form. */
public class CheckoutInfoPage extends BasePage {

    private final By firstName = dataTest("firstName");
    private final By lastName = dataTest("lastName");
    private final By postalCode = dataTest("postalCode");
    private final By continueButton = dataTest("continue");
    private final By errorMessage = dataTest("error");

    public CheckoutInfoPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutInfoPage fillDetails(String first, String last, String zip) {
        type(firstName, first);
        type(lastName, last);
        type(postalCode, zip);
        return this;
    }

    public CheckoutOverviewPage continueToOverview() {
        click(continueButton);
        return new CheckoutOverviewPage(driver);
    }

    /** Submit when a validation error is expected. */
    public CheckoutInfoPage submitExpectingError() {
        click(continueButton);
        return this;
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }
}
