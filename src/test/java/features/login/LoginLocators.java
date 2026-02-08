package features.login;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

public class LoginLocators {

    private LoginLocators(){} // implements encapsulation
    // limit visibility of field, method, constructor to only within own class
    // to enforce that this class is just a locator container //not allow access or modification

    //public = can be accessed
    //static = cannot be instantiated
    //final = can not be modified or overridden

    public static final By USERNAME_INPUT = AppiumBy.accessibilityId("test-Username");
    public static final By PASSWORD_INPUT = AppiumBy.accessibilityId("test-Password");
    public static final By LOGIN_BUTTON = AppiumBy.accessibilityId("test-LOGIN");

    //LOGIN ERROR MESSAGE FOR INCORRECT LOGIN CREDENTIALS



    //LOGIN ERROR MESSAGE FOR BLOCKED USER

}
