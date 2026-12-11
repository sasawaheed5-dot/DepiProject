package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BLoginFunctionality extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=account/login";

    // 2. Constructor
    public BLoginFunctionality(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By emailField = By.id("input-email");
    private final By passwordField = By.id("input-password");
    private final By loginButton = By.cssSelector("input[value='Login']");
    private final By error = By.cssSelector("div.alert-danger");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void login(String email, String password) {
        type(emailField, email);
        type(passwordField, password);
        click(loginButton);
    }

    public boolean isLoggedIn() {
        return urlHas("route=account/account");
    }

    public boolean isErrorDisplayed() {
        return isVisible(error);
    }

    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().contains("route=account/login");
    }
}
