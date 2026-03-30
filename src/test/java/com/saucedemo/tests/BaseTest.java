package com.saucedemo.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Base class for all tests containing common configurations.
 */
abstract class BaseTest {
    protected static final Logger log = LoggerFactory.getLogger(BaseTest.class);

    @BeforeAll
    static void setup() {
        log.info("Setting up Selenide and Allure configuration");
        Configuration.browser = "firefox";
        Configuration.browserSize = "1920x1080";
        Configuration.headless = false;
        Configuration.timeout = 10000;
        
        // Firefox specific options to disable popups and notifications
        Configuration.browserCapabilities = getFirefoxOptions();
        
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(true));
    }

    private static FirefoxOptions getFirefoxOptions() {
        FirefoxOptions options = new FirefoxOptions();
        options.addPreference("dom.webnotifications.enabled", false);
        options.addPreference("dom.push.enabled", false);
        options.addPreference("dom.disable_open_during_load", true);
        options.addPreference("signon.rememberSignons", false);
        options.addPreference("privacy.cpd.passwords", true);

        // Handle unhandled prompts automatically in Firefox
        options.setUnhandledPromptBehaviour(org.openqa.selenium.UnexpectedAlertBehaviour.ACCEPT);
        return options;
    }

    @AfterEach
    void tearDown() {
        log.info("Closing browser after test");
        Selenide.closeWebDriver();
    }
}
