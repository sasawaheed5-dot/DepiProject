package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;
import java.util.stream.Collectors;

public class MZ04RelatedProducts extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=product/product&product_id=40";

    // 2. Constructor
    public MZ04RelatedProducts(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By title = By.cssSelector("#content h1");
    private final By relatedHeading = By.xpath("//*[self::h2 or self::h3][contains(normalize-space(), 'Related Products')]");
    private final By relatedProducts = By.cssSelector("#content .product-thumb");
    private final By productName = By.cssSelector(".caption h4 a");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public String getTitle() {
        return getText(title);
    }

    public void scrollToRelatedProducts() {
        WebElement heading = wait.until(ExpectedConditions.presenceOfElementLocated(relatedHeading));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", heading);
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(relatedProducts));
    }

    public List<String> getRelatedProductNames() {
        return driver.findElements(relatedProducts).stream()
                .map(p -> p.findElement(productName).getText())
                .collect(Collectors.toList());
    }

    public void openFirstRelatedProduct() {
        String oldUrl = driver.getCurrentUrl();
        WebElement first = driver.findElements(relatedProducts).get(0).findElement(productName);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", first);
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe(oldUrl)));
        visible(title);
    }
}
