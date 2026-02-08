package org.example.driver;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.time.Duration;

public class DriverFactory {

    public static WebDriver createWebDriver() throws URISyntaxException, MalformedURLException {

        try {
        //Use File java method to not hard code app binary path
        File f = new File("src");
        File fs = new File(f, "Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");

        //Step 2: Declare the appium server url, created variable of type String
        //Creating a URI object from the string to create connection to Appium server
        String urlString = "http://127.0.0.1:4723";
        URL url = new URI(urlString).toURL();

        //Step 1: //Add Capabilities to set parameters to start an Appium session
        //Used uiAutomator2 because it has better validation, and it is type safety (compile-time checks, offers targeted configuration)
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setAppWaitActivity("*"); // Android-specific capability; defines name of the application activity where Appium driver should wait for upon startUp
        options.setPlatformVersion("16");
        options.setApp(fs.getAbsolutePath());  //avoids hardcoding, so we can place in another machine (working with other QAs)
        options.setAppWaitDuration(Duration.ofSeconds(30));

        return new AndroidDriver(
                new URI(urlString).toURL(), options);
          //  driver.context("NATIVE_APP");
    } catch (Exception e) {
            throw new RuntimeException("Failed to start Appium Driver", e);

        }
    }
}
