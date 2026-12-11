package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Random;

public class CategoriesPage {

    // variables
    private String url = "https://awesomeqa.com/ui/index.php?route=common/home";
    private Random random = new Random();

    //driver
    WebDriver driver;

    //constructors
    public CategoriesPage(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    private By allMainCategories = By.xpath("//*[@id=\"menu\"]//ul[contains(@class,\"navbar-nav\")]/li");
    private By dropdownMainCategories = By.xpath("//*[@id=\"menu\"]//ul[contains(@class,\"navbar-nav\")]/li[contains(@class,\"dropdown\")]");
    private By heading = By.xpath("//div[@id=\"content\"]/*[self::h1 or self::h2][1]");

    //methods
    public void open() {
        driver.get(url);
    }

    public String selectRandomMainCategory() {
        List<WebElement> mains = driver.findElements(allMainCategories);
        WebElement link = mains.get(random.nextInt(mains.size())).findElement(By.xpath("./a"));
        String name = link.getText().trim();
        driver.get(link.getAttribute("href"));
        return name;
    }

    public String selectRandomSubCategory() {
        List<WebElement> mains = driver.findElements(dropdownMainCategories);
        WebElement main = mains.get(random.nextInt(mains.size()));
        new Actions(driver).moveToElement(main).perform();
        List<WebElement> subs = main.findElements(By.xpath(".//div[contains(@class,\"dropdown-menu\")]//li/a"));
        WebElement sub = subs.get(random.nextInt(subs.size()));
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(sub));
        String name = sub.getText().replaceAll("\\s*\\(\\d+\\)$", "").trim();
        sub.click();
        return name;
    }

    public String getHeading() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(heading));
        return driver.findElement(heading).getText();
    }

}