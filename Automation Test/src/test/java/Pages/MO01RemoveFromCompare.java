package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MO01RemoveFromCompare extends TC10AddItemsToCompareList {

    // 2. Constructor
    public MO01RemoveFromCompare(WebDriver driver) {
        super(driver);
    }

    // 4. Actions & Getters
    public void removeProduct(int productId) {
        click(By.cssSelector("#content a[href*='remove=" + productId + "']"));
        visible(By.cssSelector(".alert-success"));
    }

    public boolean isProductRemoved(String name) {
        return driver.findElements(compareLink(name)).isEmpty();
    }
}
