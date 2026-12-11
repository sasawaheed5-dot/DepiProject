package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SearchPage {

    // variables
    private String url = "https://awesomeqa.com/ui/index.php?route=common/home";

    //driver
    WebDriver driver;

    //constructors
    public SearchPage(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    private By searchField = By.xpath("//input[@name=\"search\"]");
    private By searchButton = By.xpath("//div[@id=\"search\"]//button");
    private By heading = By.xpath("//div[@id=\"content\"]/*[self::h1 or self::h2][1]");
    private By productNames = By.xpath("//div[contains(@class,\"product-thumb\")]//h4/a");

    //methods
    public void open() {
        driver.get(url);
    }

    public void search(String keyword) {
        driver.findElement(searchField).clear();
        driver.findElement(searchField).sendKeys(keyword);
        driver.findElement(searchButton).click();
    }

    public String getHeading() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(heading));
        return driver.findElement(heading).getText();
    }

    public List<String> getProductNames() {
        List<String> names = new ArrayList<>();
        for (WebElement product : driver.findElements(productNames)) {
            names.add(product.getText());
        }
        return names;
    }

}