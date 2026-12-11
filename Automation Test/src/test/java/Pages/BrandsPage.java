package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class BrandsPage {

    // variables
    private String url = "https://awesomeqa.com/ui/index.php?route=product/manufacturer";
    private Random random = new Random();

    //driver
    WebDriver driver;

    //constructors
    public BrandsPage(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    private By heading = By.xpath("//div[@id=\"content\"]/*[self::h1 or self::h2][1]");
    private By brandLinks = By.xpath("//div[@id=\"content\"]//a[contains(@href,\"manufacturer_id\")]");

    //methods
    public void open() {
        driver.get(url);
    }

    public String getHeading() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(heading));
        return driver.findElement(heading).getText();
    }

    public String selectRandomBrand() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(brandLinks));
        List<WebElement> brands = driver.findElements(brandLinks);
        WebElement brand = brands.get(random.nextInt(brands.size()));
        String name = brand.getText().trim();
        driver.get(brand.getAttribute("href"));
        return name;
    }

}