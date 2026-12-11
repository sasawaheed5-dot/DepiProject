package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ENewsletterSubscription extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=account/newsletter";

    // 2. Constructor
    public ENewsletterSubscription(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By yes = By.cssSelector("input[name='newsletter'][value='1']");
    private final By no = By.cssSelector("input[name='newsletter'][value='0']");
    private final By continueButton = By.cssSelector("input[value='Continue']");
    private final By successAlert = By.cssSelector("div.alert-success");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void subscribe(boolean subscribe) {
        click(subscribe ? yes : no);
        click(continueButton);
    }


    public boolean isSuccessDisplayed() {
        return isVisible(successAlert);
    }
}
