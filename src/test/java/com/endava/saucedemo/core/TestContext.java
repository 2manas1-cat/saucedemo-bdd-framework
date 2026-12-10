package com.endava.saucedemo.core;

import org.openqa.selenium.WebDriver;

// PicoContainer shares one context within a scenario and creates a new one per scenario.
public class TestContext {

    private WebDriver driver;

    public WebDriver getDriver() {
        return driver;
    }

    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }
}
