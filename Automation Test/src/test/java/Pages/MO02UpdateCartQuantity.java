package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class MO02UpdateCartQuantity {
    private WebDriver driver;
    private WebDriverWait wait;

    public MO02UpdateCartQuantity(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void updateCartQuantity(int newQuantity) {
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

        double price = Double.parseDouble(product.findElement(By.xpath("./td[last()-1]")).getText().replace("$", "").replace(",", ""));
        WebElement input = product.findElement(By.xpath(".//input[starts-with(@name,'quantity')]"));
        input.clear();
        input.sendKeys(String.valueOf(newQuantity));
        product.findElement(By.xpath(".//button[@type='submit']")).click();
        visible("//*[contains(@class,'alert-success')]");

        product = visible(productRow);
        Assert.assertEquals(product.findElement(By.xpath(".//input[starts-with(@name,'quantity')]")).getAttribute("value"), String.valueOf(newQuantity));
        double total = Double.parseDouble(product.findElement(By.xpath("./td[last()]")).getText().replace("$", "").replace(",", ""));
        Assert.assertEquals(total, price * newQuantity, 0.001, "Incorrect line total");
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
