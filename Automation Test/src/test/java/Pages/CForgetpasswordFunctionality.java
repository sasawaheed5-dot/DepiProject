package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CForgetpasswordFunctionality extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=account/forgotten";

    // 2. Constructor
    public CForgetpasswordFunctionality(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By emailField = By.id("input-email");
    private final By continueButton = By.cssSelector("input[value='Continue']");
    private final By successAlert = By.cssSelector("div.alert-success");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void requestReset(String email) {
        type(emailField, email);
        click(continueButton);
    }


    public boolean isSuccessDisplayed() {
        return isVisible(successAlert);
    }
}
