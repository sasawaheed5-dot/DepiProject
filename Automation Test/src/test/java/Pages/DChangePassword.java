package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DChangePassword extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=account/password";

    // 2. Constructor
    public DChangePassword(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By passwordField = By.id("input-password");
    private final By confirmField = By.id("input-confirm");
    private final By continueButton = By.cssSelector("input[type='submit']");
    private final By successAlert = By.cssSelector("div.alert-success");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void changePassword(String password, String confirm) {
        type(passwordField, password);
        type(confirmField, confirm);
        click(continueButton);
    }


    public boolean isSuccessDisplayed() {
        return isVisible(successAlert);
    }
}
