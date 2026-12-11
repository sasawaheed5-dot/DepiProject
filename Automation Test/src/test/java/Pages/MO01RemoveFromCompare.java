package Pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import java.time.Duration;

public class MO01RemoveFromCompare {
    private WebDriver driver;
    private WebDriverWait wait;

    public MO01RemoveFromCompare(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void removeFromCompare() {
        driver.get("https://awesomeqa.com/ui/index.php?route=product/product&product_id=28");
        Assert.assertEquals(visible("//*[@id='content']//h1").getText(), "HTC Touch HD");
        click("//*[@id='content']//button[contains(@onclick,'compare.add')]");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[contains(@class,'alert-success')]"), "HTC Touch HD"));

        driver.get("https://awesomeqa.com/ui/index.php?route=product/product&product_id=29");
        Assert.assertEquals(visible("//*[@id='content']//h1").getText(), "Palm Treo Pro");
        click("//*[@id='content']//button[contains(@onclick,'compare.add')]");
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.xpath("//*[contains(@class,'alert-success')]"), "Palm Treo Pro"));

        driver.get("https://awesomeqa.com/ui/index.php?route=product/compare");
        Assert.assertEquals(visible("//*[@id='content']//h1").getText(), "Product Comparison");
        String first = "//div[@id='content']//table//a[normalize-space()='HTC Touch HD']";
        String second = "//div[@id='content']//table//a[normalize-space()='Palm Treo Pro']";
        Assert.assertTrue(visible(first).isDisplayed());
        Assert.assertTrue(visible(second).isDisplayed());

        click("//*[@id='content']//a[contains(@href,'remove=28')]");
        visible("//*[contains(@class,'alert-success')]");
        Assert.assertTrue(driver.findElements(By.xpath(first)).isEmpty(), "Removed product is still present");
        Assert.assertTrue(visible(second).isDisplayed(), "Other product should remain");
    }

    private WebElement visible(String xpath) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
    }

    private void click(String xpath) {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
    }
}
