package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ARegistration_Functionality extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=account/register";

    // 2. Constructor
    public ARegistration_Functionality(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By firstName = By.id("input-firstname");
    private final By lastName = By.id("input-lastname");
    private final By emailField = By.id("input-email");
    private final By telephoneField = By.id("input-telephone");
    private final By passwordField = By.id("input-password");
    private final By confirmField = By.id("input-confirm");
    private final By newsletter = By.name("newsletter");
    private final By agree = By.name("agree");
    private final By continueButton = By.cssSelector("input[value='Continue']");
    private final By error = By.cssSelector("div.text-danger, div.alert-danger");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void register(String first, String last, String email, String telephone, String password, String confirm) {
        type(firstName, first);
        type(lastName, last);
        type(emailField, email);
        type(telephoneField, telephone);
        type(passwordField, password);
        type(confirmField, confirm);
        click(newsletter);
        click(agree);
        click(continueButton);
    }

    public boolean isRegistered() {
        return urlHas("route=account/success");
    }

    public boolean isErrorDisplayed() {
        return isVisible(error);
    }
}
