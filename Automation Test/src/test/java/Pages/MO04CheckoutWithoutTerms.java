package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MO04CheckoutWithoutTerms extends TC12CreateOrder {

    // 2. Constructor
    public MO04CheckoutWithoutTerms(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By warning = By.cssSelector("#collapse-payment-method .alert-danger");
    private final By confirm = By.id("button-confirm");

    // 4. Actions & Getters
    public String getTermsWarning() {
        return getText(warning);
    }

    public boolean isConfirmBlocked() {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(confirm));
    }
}
