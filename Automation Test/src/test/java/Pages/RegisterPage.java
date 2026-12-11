package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=account/register";

    // 2. Constructor
    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By firstNameField = By.name("firstname");
    private final By lastNameField = By.name("lastname");
    private final By emailField = By.name("email");
    private final By telephoneField = By.name("telephone");
    private final By passwordField = By.name("password");
    private final By confirmField = By.name("confirm");
    private final By agree = By.name("agree");
    private final By continueButton = By.cssSelector("input[value='Continue']");
    private final By heading = By.cssSelector("#content > h1");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void register(String first, String last, String email, String telephone, String password) {
        type(firstNameField, first);
        type(lastNameField, last);
        type(emailField, email);
        type(telephoneField, telephone);
        type(passwordField, password);
        type(confirmField, password);
        click(agree);
        click(continueButton);
    }

    public String getSuccessMessage() {
        wait.until(ExpectedConditions.urlContains("route=account/success"));
        return getText(heading);
    }
}
