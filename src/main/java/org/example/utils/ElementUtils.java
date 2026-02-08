package org.example.utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ElementUtils {

    public static void type(WebDriver driver, By locator, String text) {
        WebElement element = WaitUtils.waitForVisibilityOfElementLocated(driver, locator, 10);
        element.sendKeys(text);
    }

    public static void click(WebDriver driver, By locator) {
        WaitUtils.waitForVisibilityOfElementLocated(driver, locator, 10).click();
    }

}
