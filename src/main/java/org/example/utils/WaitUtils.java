package org.example.utils;


import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {

//    public WebDriverWait wait;

//    public WaitUtils(WebDriver driver, int timeOutInSeconds) {
//        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSeconds));
//    }

    public static WebElement waitForVisibilityOfElementLocated (WebDriver driver,  By locator, int timeOutInSeconds) {
        WebDriverWait wait = new WebDriverWait (driver, Duration.ofSeconds(timeOutInSeconds));
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
}
