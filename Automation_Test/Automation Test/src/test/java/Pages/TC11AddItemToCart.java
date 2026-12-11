package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TC11AddItemToCart extends BasePage {

    // 2. Constructor
    public TC11AddItemToCart(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By title = By.cssSelector("#content h1");
    private final By quantity = By.id("input-quantity");
    private final By cartButton = By.id("button-cart");
    private final By cartTotal = By.id("cart-total");
    private final By alert = By.cssSelector(".alert-success");

    // 4. Actions & Getters
    public void openProduct(int productId) {
        driver.get("https://awesomeqa.com/ui/index.php?route=product/product&product_id=" + productId);
    }

    public void addToCart(String name) {
        type(quantity, "1");
        click(cartButton);
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.textToBePresentInElementLocated(cartTotal, "1 item(s)"),
                    ExpectedConditions.textToBePresentInElementLocated(alert, name)));
        } catch (TimeoutException e) {
            // The cart page is checked anyway
        }
    }

    public void openCart() {
        driver.get("https://awesomeqa.com/ui/index.php?route=checkout/cart");
    }

    public String getTitle() {
        return getText(title);
    }

    public String getQuantity(String name) {
        return visible(productRow(name)).findElement(quantityInput()).getAttribute("value");
    }

    protected By productRow(String name) {
        return By.xpath("//div[@id='content']//table//tr[.//a[normalize-space()='" + name
                + "'] and .//input[starts-with(@name,'quantity')]]");
    }

    protected By quantityInput() {
        return By.cssSelector("input[name^='quantity']");
    }
}
