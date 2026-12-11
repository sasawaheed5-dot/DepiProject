package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;

public class MZ03ProductImage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=product/product&product_id=40";

    // 2. Constructor
    public MZ03ProductImage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By productImage = By.cssSelector("#content .thumbnails img");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public String getImageSource() {
        return visible(productImage).getAttribute("src");
    }

    public void openImageInNewTab(String imageSource) {
        ((JavascriptExecutor) driver).executeScript("window.open(arguments[0], '_blank');", imageSource);
        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(tabs.get(tabs.size() - 1));
        wait.until(ExpectedConditions.urlToBe(imageSource));
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isImageLoaded() {
        Boolean loaded = (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return document.images.length > 0 && document.images[0].complete"
                        + " && document.images[0].naturalWidth > 0;");
        return Boolean.TRUE.equals(loaded);
    }
}
