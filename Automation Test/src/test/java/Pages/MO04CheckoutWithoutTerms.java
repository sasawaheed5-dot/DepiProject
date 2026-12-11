package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;
import org.openqa.selenium.support.ui.Select;

public class MO04CheckoutWithoutTerms {
    private WebDriver driver;
    private WebDriverWait wait;

    public MO04CheckoutWithoutTerms(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void checkoutWithoutTerms() {
        driver.get("https://awesomeqa.com/ui/index.php?route=product/product&product_id=29");
        Assert.assertEquals(visible("//*[@id='content']//h1").getText(), "Palm Treo Pro");
        fill("//*[@id='input-quantity']", "1");
        click("//*[@id='button-cart']");
        // Wait for the cart update, not only the temporary success message.
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[@id='cart-total']"), "1 item(s)"),
                ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[contains(@class,'alert-success')]"), "Palm Treo Pro")));
        } catch (TimeoutException e) {
            // Check the actual cart even if the notification was missed.
        }
        driver.get("https://awesomeqa.com/ui/index.php?route=checkout/cart");
        Assert.assertTrue(visible("//*[@id='content']//h1").getText().startsWith("Shopping Cart"));
        String productRow = "//div[@id='content']//table//tr[.//a[normalize-space()='Palm Treo Pro'] and .//input[starts-with(@name,'quantity')]]";
        WebElement product = visible(productRow);
        Assert.assertTrue(product.isDisplayed());
        Assert.assertEquals(product.findElement(By.xpath(".//input[starts-with(@name,'quantity')]")).getAttribute("value"), "1");

        Assert.assertTrue(driver.findElements(By.xpath("//*[contains(@class,'alert-danger')]")).isEmpty(), "Cart warning blocks checkout");
        click("//*[@id='content']//a[contains(@href,'route=checkout/checkout')]");
        wait.until(ExpectedConditions.urlContains("route=checkout/checkout"));
        click("//*[@id='collapse-checkout-option']//input[@value='guest']");
        click("//*[@id='button-account']");

        fill("//*[@id='input-payment-firstname']", "Demo");
        fill("//*[@id='input-payment-lastname']", "Tester");
        fill("//*[@id='input-payment-email']", "qa" + System.currentTimeMillis() + "@example.com");
        fill("//*[@id='input-payment-telephone']", "2025550101");
        fill("//*[@id='input-payment-address-1']", "100 Test Street");
        fill("//*[@id='input-payment-city']", "Los Angeles");
        fill("//*[@id='input-payment-postcode']", "90001");
        new Select(wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='input-payment-country']"))))
                .selectByVisibleText("United States");
        // The state list reloads after selecting the country.
        wait.until(d -> {
            try {
                WebElement zone = d.findElement(By.xpath("//*[@id='input-payment-zone']"));
                if (!zone.isDisplayed() || !zone.isEnabled()) return false;
                new Select(zone).selectByVisibleText("California");
                return new Select(d.findElement(By.xpath("//*[@id='input-payment-zone']"))).getFirstSelectedOption().getText().equals("California");
            } catch (StaleElementReferenceException | NoSuchElementException | UnsupportedOperationException e) {
                return false;
            }
        });
        String address = "//*[@id='collapse-payment-address']//input[@name='shipping_address']";
        if (!driver.findElements(By.xpath(address)).isEmpty() && driver.findElement(By.xpath(address)).isDisplayed()) {
            if (!visible(address).isSelected()) click(address);
        }
        click("//*[@id='button-guest']");
        String shipping = "//*[@id='collapse-shipping-method']//input[@name='shipping_method']";
        if (!visible(shipping).isSelected()) click(shipping);
        click("//*[@id='button-shipping-method']");
        String cash = "//*[@id='collapse-payment-method']//input[@name='payment_method' and @value='cod']";
        if (!visible(cash).isSelected()) click(cash);
        String agreement = "//*[@id='collapse-payment-method']//input[@name='agree']";

        if (visible(agreement).isSelected()) click(agreement);
        click("//*[@id='button-payment-method']");
        String warning = visible("//*[@id='collapse-payment-method']//*[contains(@class,'alert-danger')]").getText();
        Assert.assertTrue(warning.toLowerCase().contains("agree"), "Expected terms warning");
        Assert.assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@id='button-confirm']"))), "Order confirmation should be blocked");
    }

    private WebElement visible(String xpath) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
    }

    private void click(String xpath) {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
    }

    private void fill(String xpath, String value) {
        WebElement element = visible(xpath);
        element.clear();
        element.sendKeys(value);
    }
}
