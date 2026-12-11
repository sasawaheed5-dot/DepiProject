package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import java.util.stream.Collectors;

public class MZ01BreadcrumbNavigation extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?path=20_27&route=product/category";

    // 2. Constructor
    public MZ01BreadcrumbNavigation(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By heading = By.xpath("//div[@id='content']/*[self::h1 or self::h2][1]");
    private final By productTitle = By.cssSelector("#content h1");
    private final By breadcrumb = By.cssSelector("ul.breadcrumb");

    private By productLink(String name) {
        return By.xpath("//div[contains(@class,'product-thumb')]//a[normalize-space()='" + name + "']");
    }

    private By breadcrumbLink(String name) {
        return By.xpath("//ul[contains(@class,'breadcrumb')]//a[normalize-space()='" + name + "']");
    }

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void openProduct(String name) {
        click(productLink(name));
    }

    public boolean isOnProductPage(String productId) {
        return urlHas("product_id=" + productId) && urlHas("route=product/product");
    }

    public boolean isOnCategoryPage(String path) {
        return urlHas("route=product/category") && urlHas("path=" + path);
    }

    public String getHeading() {
        return getText(heading);
    }

    public String getProductTitle() {
        return getText(productTitle);
    }

    public boolean isBreadcrumbDisplayed() {
        return isVisible(breadcrumb);
    }

    public List<String> getBreadcrumbTrail() {
        return visible(breadcrumb).findElements(By.tagName("li")).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .filter(text -> !text.isEmpty())
                .collect(Collectors.toList());
    }

    public void clickBreadcrumb(String name) {
        click(breadcrumbLink(name));
    }
}
