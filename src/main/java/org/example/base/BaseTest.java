package org.example.base;

import org.example.driver.DriverFactory;
import org.openqa.selenium.WebDriver;

import java.net.MalformedURLException;
import java.net.URISyntaxException;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() throws MalformedURLException, URISyntaxException {
        driver = DriverFactory.createWebDriver();
    }

    @AfterMethod
    public void tearDwon() {
        if (driver != null) {
            driver.quit();
        }
    }
}
