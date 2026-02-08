package org.example.utils;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;

import java.util.NoSuchElementException;

public class AppiumHelperUtils {

    public static AppiumDriver driver;

    public static boolean scrollDownGesture() {
        try {
            driver.findElement(AppiumBy.androidUIAutomator(
                    "new uiScrollable(new UiSelecctor().scrollable(true).scrollForward()"));
            return true;
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
