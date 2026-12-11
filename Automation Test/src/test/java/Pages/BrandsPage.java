package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.Random;

public class BrandsPage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=product/manufacturer";

    // 2. Constructor
    public BrandsPage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By brandLinks = By.cssSelector("#content a[href*='manufacturer_id']");
    private final By heading = By.xpath("//div[@id='content']/*[self::h1 or self::h2][1]");
    private final Random random = new Random();

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public String selectRandomBrand() {
        wait.until(ExpectedConditions.presenceOfElementLocated(brandLinks));
        List<WebElement> brands = driver.findElements(brandLinks);
        WebElement brand = brands.get(random.nextInt(brands.size()));
        String name = brand.getText().trim();
        driver.get(brand.getAttribute("href"));
        return name;
    }

    public String getHeading() {
        return getText(heading);
    }
}
