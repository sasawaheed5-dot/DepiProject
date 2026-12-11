package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class TC12CreateOrder extends TC11AddItemToCart {

    // 2. Constructor
    public TC12CreateOrder(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By checkoutLink = By.cssSelector("#content a[href*='route=checkout/checkout']");
    private final By guestOption = By.cssSelector("#collapse-checkout-option input[value='guest']");
    private final By accountButton = By.id("button-account");
    private final By country = By.id("input-payment-country");
    private final By zone = By.id("input-payment-zone");
    private final By sameAddress = By.cssSelector("#collapse-payment-address input[name='shipping_address']");
    private final By guestButton = By.id("button-guest");
    private final By shippingMethod = By.cssSelector("#collapse-shipping-method input[name='shipping_method']");
    private final By shippingButton = By.id("button-shipping-method");
    private final By cash = By.cssSelector("#collapse-payment-method input[value='cod']");
    private final By agreement = By.cssSelector("#collapse-payment-method input[name='agree']");
    private final By paymentButton = By.id("button-payment-method");
    private final By confirmButton = By.id("button-confirm");
    private final By confirmPanel = By.id("collapse-checkout-confirm");

    // 4. Actions & Getters
    public boolean hasCartWarning() {
        return !driver.findElements(By.cssSelector(".alert-danger")).isEmpty();
    }

    public void startGuestCheckout() {
        click(checkoutLink);
        wait.until(ExpectedConditions.urlContains("route=checkout/checkout"));
        click(guestOption);
        click(accountButton);
    }

    public void fillBillingDetails(String email) {
        type(By.id("input-payment-firstname"), "Demo");
        type(By.id("input-payment-lastname"), "Tester");
        type(By.id("input-payment-email"), email);
        type(By.id("input-payment-telephone"), "2025550101");
        type(By.id("input-payment-address-1"), "100 Test Street");
        type(By.id("input-payment-city"), "Los Angeles");
        type(By.id("input-payment-postcode"), "90001");
        new Select(visible(country)).selectByVisibleText("United States");
        // The state list reloads after selecting the country
        wait.until(d -> {
            try {
                new Select(d.findElement(zone)).selectByVisibleText("California");
                return new Select(d.findElement(zone)).getFirstSelectedOption().getText().equals("California");
            } catch (StaleElementReferenceException | NoSuchElementException | UnsupportedOperationException e) {
                return false;
            }
        });
        if (!driver.findElements(sameAddress).isEmpty() && driver.findElement(sameAddress).isDisplayed()) {
            setChecked(sameAddress, true);
        }
        click(guestButton);
    }

    public void chooseShippingMethod() {
        setChecked(shippingMethod, true);
        click(shippingButton);
    }

    public void chooseCashOnDelivery(boolean acceptTerms) {
        setChecked(cash, true);
        setChecked(agreement, acceptTerms);
        click(paymentButton);
    }

    public String getConfirmationSummary() {
        visible(confirmButton);
        return getText(confirmPanel);
    }

    public void confirmOrder() {
        click(confirmButton);
        wait.until(ExpectedConditions.urlContains("route=checkout/success"));
    }

    private void setChecked(By locator, boolean checked) {
        if (visible(locator).isSelected() != checked) {
            click(locator);
        }
    }
}
