package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MO03RemoveFromCart extends TC11AddItemToCart {

    // 2. Constructor
    public MO03RemoveFromCart(WebDriver driver) {
        super(driver);
    }

    // 4. Actions & Getters
    public void removeProduct(String name) {
        visible(productRow(name)).findElement(By.cssSelector("button[onclick*='cart.remove']")).click();
    }

    public boolean isCartEmpty() {
        return wait.until(ExpectedConditions.textToBePresentInElementLocated(By.id("content"), "Your shopping cart is empty!"));
    }

    public boolean isProductRemoved(String name) {
        return driver.findElements(productRow(name)).isEmpty();
    }
}
