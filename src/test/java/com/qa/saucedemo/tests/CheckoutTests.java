package com.qa.saucedemo.tests;

import com.qa.saucedemo.base.BaseTest;
import com.qa.saucedemo.pages.CheckoutCompletePage;
import com.qa.saucedemo.pages.CheckoutInfoPage;
import com.qa.saucedemo.pages.CheckoutOverviewPage;
import com.qa.saucedemo.pages.InventoryPage;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

import static org.testng.Assert.assertEquals;

public class CheckoutTests extends BaseTest {

    private static final double TAX_RATE = 0.08;

    private CheckoutInfoPage goToCheckout(String... products) {
        InventoryPage inventory = openLoginPage().loginAsStandardUser();
        for (String product : products) {
            inventory.addToCart(product);
        }
        return inventory.openCart().checkout();
    }

    @Test(groups = {"smoke", "regression"},
          description = "TC_CHK_01: End-to-end purchase - login, add to cart, checkout, order confirmation")
    public void endToEndPurchase() {
        step("Add 2 products and go to checkout");
        CheckoutOverviewPage overview = goToCheckout("Sauce Labs Backpack", "Sauce Labs Bike Light")
                .fillDetails("Test", "User", "411001")
                .continueToOverview();

        assertEquals(overview.getItemNames(), List.of("Sauce Labs Backpack", "Sauce Labs Bike Light"));

        step("Finish the order");
        CheckoutCompletePage complete = overview.finish();
        assertEquals(complete.getConfirmationHeader(), "Thank you for your order!");

        step("Back home - cart should be empty");
        assertEquals(complete.backHome().getCartBadgeCount(), 0);
    }

    @Test(groups = "regression",
          description = "TC_CHK_02: Order summary - item total, 8% tax and grand total are calculated correctly")
    public void orderTotalsAreCorrect() {
        CheckoutOverviewPage overview = goToCheckout(
                "Sauce Labs Backpack", "Sauce Labs Fleece Jacket", "Sauce Labs Onesie")
                .fillDetails("Test", "User", "411001")
                .continueToOverview();

        double expectedSubtotal = round(overview.sumOfItemPrices());
        double expectedTax = round(expectedSubtotal * TAX_RATE);

        assertEquals(overview.getSubtotal(), expectedSubtotal, 0.001, "Item total");
        assertEquals(overview.getTax(), expectedTax, 0.001, "Tax");
        assertEquals(overview.getTotal(), round(expectedSubtotal + expectedTax), 0.001, "Total");
    }

    @DataProvider(name = "missingCustomerInfo")
    public Object[][] missingCustomerInfo() {
        return new Object[][]{
                {"", "User", "411001", "Error: First Name is required"},
                {"Test", "", "411001", "Error: Last Name is required"},
                {"Test", "User", "", "Error: Postal Code is required"},
        };
    }

    @Test(groups = "regression", dataProvider = "missingCustomerInfo",
          description = "TC_CHK_03: Checkout form validation for each mandatory field")
    public void checkoutFormValidation(String first, String last, String zip, String expectedError) {
        CheckoutInfoPage info = goToCheckout("Sauce Labs Backpack")
                .fillDetails(first, last, zip)
                .submitExpectingError();

        assertEquals(info.getErrorMessage(), expectedError);
    }

    private static double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
