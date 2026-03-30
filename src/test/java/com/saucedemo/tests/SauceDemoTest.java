package com.saucedemo.tests;

import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.saucedemo.data.Constants.*;
import static org.assertj.core.api.Assertions.assertThat;

@Epic("E-commerce UI Tests")
@Feature("SauceDemo application")
class SauceDemoTest extends BaseTest {

    private final LoginPage loginPage = new LoginPage();

    @Test
    @Story("Authorization")
    @DisplayName("Successful login with standard user")
    @Description("Verify that standard user can log in successfully")
    void testSuccessfulLogin() {
        ProductsPage productsPage = loginPage.open()
                .login(STANDARD_USER, SECRET_SAUCE);
        
        assertThat(productsPage.isOpened()).isTrue();
    }

    @Test
    @Story("Authorization")
    @DisplayName("Login failure with incorrect password")
    @Description("Verify that error message is displayed when using wrong password")
    void testLoginWithWrongPassword() {
        loginPage.open()
                .loginWithFailure(STANDARD_USER, INVALID_PASSWORD);
        
        assertThat(loginPage.getErrorMessage())
                .contains(LOGIN_ERROR_MESSAGE);
    }

    @Test
    @Story("Cart")
    @DisplayName("Add product to cart")
    @Description("Verify that a product can be added to the cart")
    void testAddToCart() {
        boolean isProductInCart = loginPage.open()
                .login(STANDARD_USER, SECRET_SAUCE)
                .addToCart(PRODUCT_BACKPACK)
                .goToCart()
                .hasProduct(PRODUCT_BACKPACK);
        
        assertThat(isProductInCart).isTrue();
    }

    @Test
    @Story("Cart")
    @DisplayName("Verify cart badge count")
    @Description("Verify that the cart badge count increases after adding products")
    void testCartBadgeCount() {
        String badgeCount = loginPage.open()
                .login(STANDARD_USER, SECRET_SAUCE)
                .addToCart(PRODUCT_BACKPACK)
                .addToCart(PRODUCT_BIKE_LIGHT)
                .getCartBadgeCount();
        
        assertThat(badgeCount).isEqualTo("2");
    }

    @Test
    @Story("Checkout")
    @DisplayName("Full checkout flow")
    @Description("Verify that a user can complete a full purchase cycle")
    void testFullCheckoutFlow() {
        boolean isOrderFinished = loginPage.open()
                .login(STANDARD_USER, SECRET_SAUCE)
                .addToCart(PRODUCT_BACKPACK)
                .goToCart()
                .checkout()
                .fillInformation(FIRST_NAME, LAST_NAME, POSTAL_CODE)
                .finish()
                .isOrderComplete();
        
        assertThat(isOrderFinished).isTrue();
    }
}
