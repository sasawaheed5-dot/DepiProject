package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class GEditAccount extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=account/edit";

    // 2. Constructor
    public GEditAccount(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By firstName = By.id("input-firstname");
    private final By lastName = By.id("input-lastname");
    private final By emailField = By.id("input-email");
    private final By telephoneField = By.id("input-telephone");
    private final By continueButton = By.cssSelector("input[value='Continue']");
    private final By successAlert = By.cssSelector("div.alert-success");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void editAccount(String first, String last, String email, String telephone) {
        type(firstName, first);
        type(lastName, last);
        type(emailField, email);
        type(telephoneField, telephone);
        click(continueButton);
    }


    public boolean isSuccessDisplayed() {
        return isVisible(successAlert);
    }
}
