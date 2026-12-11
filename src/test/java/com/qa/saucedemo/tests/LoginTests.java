package com.qa.saucedemo.tests;

import com.qa.saucedemo.base.BaseTest;
import com.qa.saucedemo.config.ConfigReader;
import com.qa.saucedemo.pages.InventoryPage;
import com.qa.saucedemo.pages.LoginPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LoginTests extends BaseTest {

    @Test(groups = {"smoke", "regression"},
          description = "TC_LOGIN_01: Valid user can log in and lands on Products page")
    public void validLoginShowsProductsPage() {
        step("Open login page and log in as standard_user");
        InventoryPage inventory = openLoginPage().loginAsStandardUser();

        step("Verify Products page is displayed");
        assertTrue(inventory.isLoaded(), "Products page should be displayed after login");
        assertTrue(inventory.getCurrentUrl().contains("inventory.html"), "URL should contain inventory.html");
    }

    @Test(groups = "regression",
          description = "TC_LOGIN_02: Locked-out user sees a clear error message")
    public void lockedOutUserIsBlocked() {
        LoginPage login = openLoginPage()
                .attemptLogin(ConfigReader.get("lockedUser"), ConfigReader.get("password"));

        assertEquals(login.getErrorMessage(), "Epic sadface: Sorry, this user has been locked out.");
    }

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"standard_user", "wrong_password", "Epic sadface: Username and password do not match any user in this service"},
                {"unknown_user", "secret_sauce", "Epic sadface: Username and password do not match any user in this service"},
                {"", "secret_sauce", "Epic sadface: Username is required"},
                {"standard_user", "", "Epic sadface: Password is required"},
                {"", "", "Epic sadface: Username is required"},
        };
    }

    @Test(groups = "regression", dataProvider = "invalidCredentials",
          description = "TC_LOGIN_03: Negative login - correct validation message for each invalid input")
    public void invalidLoginShowsValidationMessage(String username, String password, String expectedError) {
        step("Try login with username='" + username + "' password='" + password + "'");
        LoginPage login = openLoginPage().attemptLogin(username, password);

        assertEquals(login.getErrorMessage(), expectedError);
        assertTrue(login.isLoginButtonDisplayed(), "User should stay on the login page");
    }

    @Test(groups = "regression",
          description = "TC_LOGIN_04: Logout returns user to login page and blocks direct access to Products")
    public void logoutEndsSession() {
        LoginPage login = openLoginPage().loginAsStandardUser().logout();
        assertTrue(login.isLoginButtonDisplayed(), "Login page should be shown after logout");

        step("Try opening inventory.html directly after logout");
        driver().get(ConfigReader.get("baseUrl") + "inventory.html");
        assertEquals(new LoginPage(driver()).getErrorMessage(),
                "Epic sadface: You can only access '/inventory.html' when you are logged in.");
    }
}
