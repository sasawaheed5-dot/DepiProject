package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TC09Wishlist extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=product/product&path=20_27&product_id=41";

    // 2. Constructor
    public TC09Wishlist(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By title = By.cssSelector("#content h1");
    private final By wishlistButton = By.cssSelector("button[onclick*='wishlist.add']");
    private final By successAlert = By.cssSelector(".alert-success");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public String getTitle() {
        return getText(title);
    }

    public void addToWishlist() {
        click(wishlistButton);
    }

    public String getSuccessMessage() {
        return getText(successAlert);
    }
}
