package com.saucedemo.pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import io.qameta.allure.Step;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.saucedemo.data.Constants.BASE_URL;
import static com.saucedemo.data.Constants.PRODUCTS_TITLE;
import static com.codeborne.selenide.Selenide.$x;

/**
 * Login Page Object (https://www.saucedemo.com/)
 */
public class LoginPage {
    private static final Logger log = LoggerFactory.getLogger(LoginPage.class);

    private final SelenideElement usernameInput = $x("//*[@id='user-name']");
    private final SelenideElement passwordInput = $x("//*[@id='password']");
    private final SelenideElement loginButton = $x("//*[@id='login-button']");
    private final SelenideElement errorMessage = $x("//h3[@data-test='error']");

    @Step("Open login page")
    public LoginPage open() {
        log.info("Opening URL {}", BASE_URL);
        Selenide.open(BASE_URL);
        return this;
    }

    @Step("Login as user: {username} (expecting failure)")
    public LoginPage loginWithFailure(String username, String password) {
        log.info("Attempting login (expecting failure) with user: {}", username);
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        loginButton.click();
        return this;
    }

    @Step("Login as user: {username}")
    public ProductsPage login(String username, String password) {
        log.info("Attempting login (expecting success) with user: {}", username);
        usernameInput.setValue(username);
        passwordInput.setValue(password);
        loginButton.click();
        $x("//*[contains(@class, 'title')]").shouldBe(Condition.visible).shouldHave(Condition.text(PRODUCTS_TITLE));
        return new ProductsPage();
    }

    @Step("Get login error message")
    public String getErrorMessage() {
        String errorText = errorMessage.text();
        log.info("Error message displayed: {}", errorText);
        return errorText;
    }
}
