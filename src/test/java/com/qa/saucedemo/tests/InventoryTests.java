package com.qa.saucedemo.tests;

import com.qa.saucedemo.base.BaseTest;
import com.qa.saucedemo.pages.InventoryPage;
import com.qa.saucedemo.pages.ProductDetailsPage;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class InventoryTests extends BaseTest {

    @Test(groups = {"smoke", "regression"},
          description = "TC_INV_01: Products page lists all 6 products")
    public void allProductsAreListed() {
        InventoryPage inventory = openLoginPage().loginAsStandardUser();
        assertEquals(inventory.getProductCount(), 6);
    }

    @Test(groups = "regression", description = "TC_INV_02: Sort by price (low to high)")
    public void sortByPriceLowToHigh() {
        InventoryPage inventory = openLoginPage().loginAsStandardUser().sortBy("lohi");

        List<Double> actual = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Comparator.naturalOrder());
        assertEquals(actual, expected, "Prices should be in ascending order");
    }

    @Test(groups = "regression", description = "TC_INV_03: Sort by price (high to low)")
    public void sortByPriceHighToLow() {
        InventoryPage inventory = openLoginPage().loginAsStandardUser().sortBy("hilo");

        List<Double> actual = inventory.getProductPrices();
        List<Double> expected = new ArrayList<>(actual);
        expected.sort(Comparator.reverseOrder());
        assertEquals(actual, expected, "Prices should be in descending order");
    }

    @Test(groups = "regression", description = "TC_INV_04: Sort by name (Z to A)")
    public void sortByNameZToA() {
        InventoryPage inventory = openLoginPage().loginAsStandardUser().sortBy("za");

        List<String> actual = inventory.getProductNames();
        List<String> expected = new ArrayList<>(actual);
        expected.sort(Comparator.reverseOrder());
        assertEquals(actual, expected, "Names should be in Z-A order");
    }

    @Test(groups = {"smoke", "regression"},
          description = "TC_INV_05: Adding and removing products updates cart badge and buttons")
    public void addAndRemoveUpdatesCartBadge() {
        InventoryPage inventory = openLoginPage().loginAsStandardUser();
        assertEquals(inventory.getCartBadgeCount(), 0, "Cart should start empty");

        step("Add two products");
        inventory.addToCart("Sauce Labs Backpack").addToCart("Sauce Labs Bike Light");
        assertEquals(inventory.getCartBadgeCount(), 2);
        assertTrue(inventory.isRemoveButtonShown("Sauce Labs Backpack"), "Button should change to Remove");

        step("Remove one product");
        inventory.removeFromCart("Sauce Labs Backpack");
        assertEquals(inventory.getCartBadgeCount(), 1);
        assertFalse(inventory.isRemoveButtonShown("Sauce Labs Backpack"), "Button should change back to Add");
    }

    @Test(groups = "regression",
          description = "TC_INV_06: Product details page shows the same name and price as the list")
    public void productDetailsMatchListing() {
        InventoryPage inventory = openLoginPage().loginAsStandardUser().sortBy("az");
        String listedName = inventory.getProductNames().get(0);
        double listedPrice = inventory.getProductPrices().get(0);

        ProductDetailsPage details = inventory.openProduct(listedName);
        assertEquals(details.getName(), listedName);
        assertEquals(details.getPrice(), listedPrice);
        assertFalse(details.getDescription().isBlank(), "Description should not be empty");
    }
}
