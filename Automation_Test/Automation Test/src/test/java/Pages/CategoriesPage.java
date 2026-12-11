package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.Random;

public class CategoriesPage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=common/home";

    // 2. Constructor
    public CategoriesPage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By mainCategories = By.cssSelector("#menu ul.navbar-nav > li");
    private final By dropdownCategories = By.cssSelector("#menu ul.navbar-nav > li.dropdown");
    private final By subLinks = By.cssSelector("div.dropdown-menu li a");
    private final By heading = By.xpath("//div[@id='content']/*[self::h1 or self::h2][1]");
    private final Random random = new Random();

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public String selectRandomMainCategory() {
        List<WebElement> mains = driver.findElements(mainCategories);
        WebElement link = mains.get(random.nextInt(mains.size())).findElement(By.xpath("./a"));
        String name = link.getText().trim();
        driver.get(link.getAttribute("href"));
        return name;
    }

    public String selectRandomSubCategory() {
        List<WebElement> mains = driver.findElements(dropdownCategories);
        WebElement main = mains.get(random.nextInt(mains.size()));
        new Actions(driver).moveToElement(main).perform();
        List<WebElement> subs = main.findElements(subLinks);
        WebElement sub = subs.get(random.nextInt(subs.size()));
        wait.until(ExpectedConditions.visibilityOf(sub));
        String name = sub.getText().replaceAll("\\s*\\(\\d+\\)$", "").trim();
        sub.click();
        wait.until(ExpectedConditions.stalenessOf(sub));
        return name;
    }

    public String getHeading() {
        return getText(heading);
    }
}
