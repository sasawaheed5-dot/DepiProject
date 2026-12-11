package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class MO03RemoveFromCart {
    private WebDriver driver;
    private WebDriverWait wait;

    public MO03RemoveFromCart(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void removeFromCart() {
        driver.get("https://awesomeqa.com/ui/index.php?route=product/product&product_id=28");
        Assert.assertEquals(visible("//*[@id='content']//h1").getText(), "HTC Touch HD");
        fill("//*[@id='input-quantity']", "1");
        click("//*[@id='button-cart']");
        // Wait for the cart update, not only the temporary success message.
        try {
            wait.until(ExpectedConditions.or(
                ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[@id='cart-total']"), "1 item(s)"),
                ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[contains(@class,'alert-success')]"), "HTC Touch HD")));
        } catch (TimeoutException e) {
            // Check the actual cart even if the notification was missed.
        }
        driver.get("https://awesomeqa.com/ui/index.php?route=checkout/cart");
        Assert.assertTrue(visible("//*[@id='content']//h1").getText().startsWith("Shopping Cart"));
        String productRow = "//div[@id='content']//table//tr[.//a[normalize-space()='HTC Touch HD'] and .//input[starts-with(@name,'quantity')]]";
        WebElement product = visible(productRow);
        Assert.assertTrue(product.isDisplayed());
        Assert.assertEquals(product.findElement(By.xpath(".//input[starts-with(@name,'quantity')]")).getAttribute("value"), "1");

        product.findElement(By.xpath(".//button[contains(@onclick,'cart.remove')]")).click();
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[@id='content']"), "Your shopping cart is empty!"));
        Assert.assertTrue(driver.findElements(By.xpath(productRow)).isEmpty());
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
