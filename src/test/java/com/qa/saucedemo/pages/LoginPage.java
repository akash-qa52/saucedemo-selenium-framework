package com.qa.saucedemo.pages;

import com.qa.saucedemo.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private final By usernameField = dataTest("username");
    private final By passwordField = dataTest("password");
    private final By loginButton = dataTest("login-button");
    private final By errorMessage = dataTest("error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(ConfigReader.get("baseUrl"));
        waitForVisible(loginButton);
        return this;
    }

    /** Fills the form and submits. Use when the login is expected to fail. */
    public LoginPage attemptLogin(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        click(loginButton);
        return this;
    }

    /** Logs in and returns the products page. Use when the login is expected to pass. */
    public InventoryPage loginAs(String username, String password) {
        attemptLogin(username, password);
        return new InventoryPage(driver);
    }

    public InventoryPage loginAsStandardUser() {
        return loginAs(ConfigReader.get("standardUser"), ConfigReader.get("password"));
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isLoginButtonDisplayed() {
        return isDisplayed(loginButton);
    }
}
