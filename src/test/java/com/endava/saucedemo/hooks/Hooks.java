package com.endava.saucedemo.hooks;

import java.net.MalformedURLException;
import java.net.URI;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.endava.saucedemo.core.ConfigReader;
import com.endava.saucedemo.core.TestContext;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);
    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setUp(Scenario scenario) {
        boolean headless = Boolean.parseBoolean(ConfigReader.get("headless"));
        String gridUrl = ConfigReader.getOrDefault("gridUrl", "");
        ChromeOptions options = new ChromeOptions();

        // Suppress password-manager prompts in the automated browser session.
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        options.setExperimentalOption("prefs", prefs);

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1440,900");
        }

        WebDriver driver;
        if (!gridUrl.isBlank()) {
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            log.info("Starting scenario: {} | headless={} | gridUrl={}",
                    scenario.getName(), headless, gridUrl);
            try {
                driver = new RemoteWebDriver(URI.create(gridUrl).toURL(), options);
            } catch (MalformedURLException exception) {
                throw new IllegalArgumentException("Invalid gridUrl: " + gridUrl, exception);
            }
        } else {
            log.info("Starting scenario: {} | headless={} | local Chrome",
                    scenario.getName(), headless);
            driver = new ChromeDriver(options);
        }

        context.setDriver(driver);

        if (!headless) {
            driver.manage().window().maximize();
        }

        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
    }

    @After
    public void tearDown(Scenario scenario) {
        WebDriver driver = context.getDriver();
        if (driver == null) {
            return;
        }

        try {
            if (scenario.isFailed()) {
                byte[] screenshot = ((TakesScreenshot) driver)
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "Failure screenshot");
                log.info("Attached failure screenshot: {}", scenario.getName());
            }
        } catch (RuntimeException exception) {
            log.warn("Could not capture or attach failure screenshot", exception);
        } finally {
            try {
                log.info("Closing Chrome for scenario: {}", scenario.getName());
                driver.quit();
            } finally {
                context.setDriver(null);
            }
        }
    }
}
