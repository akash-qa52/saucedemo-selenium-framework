package com.qa.saucedemo.base;

import com.aventstack.extentreports.ExtentTest;
import com.qa.saucedemo.driver.DriverFactory;
import com.qa.saucedemo.pages.LoginPage;
import com.qa.saucedemo.reports.ExtentManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/** Fresh browser for every test, so tests never depend on each other. */
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }

    protected WebDriver driver() {
        return DriverFactory.getDriver();
    }

    protected LoginPage openLoginPage() {
        return new LoginPage(driver()).open();
    }

    /** Adds a readable step line to the HTML report. */
    protected void step(String message) {
        ExtentTest test = ExtentManager.getTest();
        if (test != null) {
            test.info(message);
        }
    }
}
