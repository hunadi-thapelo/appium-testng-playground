package features.login;

import org.example.base.BaseTest;
import org.testng.annotations.Test;

public class Android_LoginTests_Appium extends BaseTest {

    @Test
    public void validLoginTest() {
        LoginActions login = new LoginActions(driver);
        login.login("standard_user", "secret_sauce");
    }


    //NB: private static final Logger log = LoggerFactory.getLogger(Android_Appium.class);
/*
    public static void main(String[] args) throws URISyntaxException, MalformedURLException {


        //Use File java method to not hard code app binary path
        //--
        File f = new File("src");
        File fs = new File(f, "Android.SauceLabs.Mobile.Sample.app.2.7.1.apk");

        //Step 2: Declare the appium server url, created variable of type String
        //Creating a URI object from the string to create connection to Appium server
//        String urlString = "http://127.0.0.1:4723";
//        URL url = new URI(urlString).toURL();
//
//        //Step 1: //Add Capabilities to set parameters to start an Appium session
        //Used uiAutomator2 because it has better validation, and it is type safety (compile-time checks, offers targeted configuration)
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setDeviceName("emulator-5554");
        options.setAppWaitActivity("*"); // Android-specific capability; defines name of the application activity where Appium driver should wait for upon startUp
        options.setPlatformVersion("16");
        options.setApp(fs.getAbsolutePath());  //avoids hardcoding, so we can place in another machine (working with other QAs)
        options.setAppWaitDuration(Duration.ofSeconds(30));

        --//

        //STEP 3: Invoke the AndroidDriver - used to automate native, hybrid and web applications on emulators and real devices.
        // Extends AppiumDriver.

       //-- AndroidDriver driver = new AndroidDriver(url, options);
        //driver.context("NATIVE_APP"); //On emulators, Appium can silently land in a WebView context if the app boots with one. Add this once after driver creation:
        //WaitUtils waitOnElementToBeVisible = new WaitUtils(driver, 10);
                ---//

//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        //enter valid login credentials and login
//        WebElement usernameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                AppiumBy.accessibilityId("test-Username"))
//        );
//        WebElement passwordInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                AppiumBy.accessibilityId("test-Password"))
//        );
//        WebElement loginButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
//                AppiumBy.accessibilityId("test-LOGIN"))
//        );

        WebElement usernameInput =  waitOnElementToBeVisible.waitForVisibilityOfElementLocated(AppiumBy.accessibilityId("test-Username"));
        usernameInput.sendKeys("standard_user");

        WebElement passwordInput =  waitOnElementToBeVisible.waitForVisibilityOfElementLocated(AppiumBy.accessibilityId("test-Password"));
        passwordInput.sendKeys("secret_sauce");

        WebElement loginButton = waitOnElementToBeVisible.waitForVisibilityOfElementLocated(AppiumBy.accessibilityId("test-LOGIN"));
        loginButton.click();
    }

*/
}
