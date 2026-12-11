package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TC10AddItemsToCompareList extends BasePage {

    // 2. Constructor
    public TC10AddItemsToCompareList(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By title = By.cssSelector("#content h1");
    private final By compareButton = By.cssSelector("#content button[onclick*='compare.add']");
    private final By alert = By.cssSelector(".alert-success");

    // 4. Actions & Getters
    public void openProduct(int productId) {
        driver.get("https://awesomeqa.com/ui/index.php?route=product/product&product_id=" + productId);
    }

    public void addToCompare(String name) {
        click(compareButton);
        wait.until(ExpectedConditions.textToBePresentInElementLocated(alert, name));
    }

    public void openComparePage() {
        driver.get("https://awesomeqa.com/ui/index.php?route=product/compare");
    }

    public String getTitle() {
        return getText(title);
    }

    public boolean isProductInCompare(String name) {
        return isVisible(compareLink(name));
    }

    protected By compareLink(String name) {
        return By.xpath("//div[@id='content']//table//a[normalize-space()='" + name + "']");
    }
}
