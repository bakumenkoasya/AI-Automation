package com.saucedemo.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.$$x;

/**
 * Inventory/Products Page Object
 */
public class ProductsPage {
    private static final Logger log = LoggerFactory.getLogger(ProductsPage.class);

    private final SelenideElement title = $x("//*[contains(@class, 'title')]");
    private final SelenideElement cartIcon = $x("//*[contains(@class, 'shopping_cart_link')]");

    @Step("Verify products page is opened")
    public boolean isOpened() {
        boolean opened = title.shouldHave(Condition.text("Products")).isDisplayed();
        log.info("Products page is opened: {}", opened);
        return opened;
    }

    @Step("Add product '{productName}' to cart")
    public ProductsPage addToCart(String productName) {
        log.info("Adding product to cart: {}", productName);
        SelenideElement item = $$x("//*[contains(@class, 'inventory_item')]").findBy(Condition.text(productName));
        SelenideElement addButton = item.$x(".//button");
        addButton.shouldHave(Condition.text("Add to cart")).click();
        
        // Wait for badge to appear/update to ensure click was registered
        $x("//*[contains(@class, 'shopping_cart_badge')]").shouldBe(Condition.visible);
        
        log.info("Clicked 'Add to cart' for {}", productName);
        return this;
    }

    @Step("Navigate to cart")
    public CartPage goToCart() {
        log.info("Clicking cart icon");
        cartIcon.click();
        return new CartPage();
    }

    @Step("Get cart badge count")
    public String getCartBadgeCount() {
        String count = cartIcon.text();
        log.info("Cart badge count: {}", count);
        return count;
    }
}
