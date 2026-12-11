package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FContactUs extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=information/contact";

    // 2. Constructor
    public FContactUs(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By nameField = By.id("input-name");
    private final By emailField = By.id("input-email");
    private final By enquiry = By.id("input-enquiry");
    private final By submit = By.cssSelector("input[value='Submit']");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void sendMessage(String name, String email, String message) {
        type(nameField, name);
        type(emailField, email);
        type(enquiry, message);
        click(submit);
    }

    public boolean isSent() {
        return urlHas("contact/success");
    }
}
