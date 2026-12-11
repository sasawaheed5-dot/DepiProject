package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TC08SelectCategories extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=account/account";

    // 2. Constructor
    public TC08SelectCategories(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private By categoryLink(String name) {
        return By.linkText(name);
    }

    private By showAllLink(String name) {
        return By.xpath("//a[contains(normalize-space(.),'Show All " + name + "')]");
    }

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void showAll(String category) {
        click(categoryLink(category));
        click(showAllLink(category));
    }

    public boolean isOnCategory(String pathId) {
        return urlHas("path=" + pathId);
    }

    public void goBackToAccount() {
        driver.navigate().back();
    }

    public boolean isOnAccountPage() {
        return urlHas("route=account/account");
    }
}
