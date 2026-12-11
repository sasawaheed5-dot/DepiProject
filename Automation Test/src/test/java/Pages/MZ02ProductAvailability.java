package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MZ02ProductAvailability extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?path=24&route=product/category";

    // 2. Constructor
    public MZ02ProductAvailability(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By title = By.cssSelector("#content h1");
    private final By availability = By.xpath("//li[contains(normalize-space(.),'Availability:')]");

    private By productLink(String name) {
        return By.xpath("//a[normalize-space()='" + name + "']");
    }

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void openProduct(String name) {
        click(productLink(name));
    }

    public boolean isOnProductPage(String productId) {
        return urlHas("product_id=" + productId);
    }

    public String getTitle() {
        return getText(title);
    }

    public String getAvailability() {
        return getText(availability);
    }
}
