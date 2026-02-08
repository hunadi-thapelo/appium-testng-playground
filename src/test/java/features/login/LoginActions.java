package features.login;

import io.appium.java_client.AppiumDriver;
import org.example.utils.ElementUtils;
import org.openqa.selenium.WebDriver;

public class LoginActions {

    private WebDriver driver;

    public LoginActions(WebDriver driver) {
        this.driver = driver;
    }

    public void enterLoginUsername(String username) {
        ElementUtils.type(this.driver, LoginLocators.USERNAME_INPUT, username); // because ElementUtils type method was static we did not create an instance, but just call the method
    }

    public void enterLoginPassword(String password) {
        ElementUtils.type(this.driver, LoginLocators.PASSWORD_INPUT, password); // because ElementUtils type method was static we did not create an instance, but just call the method
    }

    public void tapLoginButton() {
        ElementUtils.click(this.driver, LoginLocators.LOGIN_BUTTON); //because ElementUtils click method was static we did not create an instance, but just call the method
    }


    public void login(String username, String password) {
        enterLoginUsername(username);
        enterLoginPassword(password);
        tapLoginButton();

    }


}
