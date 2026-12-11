package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class TC07HoverCategories extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/";
    private final Random random = new Random();
    private WebElement dropdownMenu;
    private WebElement subCategory;

    // 2. Constructor
    public TC07HoverCategories(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By mainCategories = By.cssSelector("#menu .navbar-nav > li");
    private final By dropdownLocator = By.cssSelector(".dropdown-menu");
    private final By subCategories = By.cssSelector(".dropdown-menu a");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(mainCategories));
    }

    public int getDropdownCategoriesCount() {
        return getCategoriesWithDropdown().size();
    }

    public String hoverRandomMainCategory() {
        List<WebElement> categories = getCategoriesWithDropdown();
        WebElement main = categories.get(random.nextInt(categories.size()));
        String name = main.findElement(By.xpath("./a")).getText().trim();
        new Actions(driver).moveToElement(main).pause(Duration.ofSeconds(1)).perform();
        dropdownMenu = main.findElement(dropdownLocator);
        return name;
    }

    public boolean isDropdownDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(dropdownMenu));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public int getSubCategoriesCount() {
        return dropdownMenu.findElements(subCategories).size();
    }

    public String hoverRandomSubCategory() {
        List<WebElement> subs = dropdownMenu.findElements(subCategories);
        subCategory = subs.get(random.nextInt(subs.size()));
        String name = subCategory.getText().trim();
        new Actions(driver).moveToElement(subCategory).pause(Duration.ofSeconds(1)).perform();
        return name;
    }

    public boolean isSubCategoryDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(subCategory));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    private List<WebElement> getCategoriesWithDropdown() {
        return driver.findElements(mainCategories).stream()
                .filter(c -> !c.findElements(dropdownLocator).isEmpty())
                .collect(Collectors.toList());
    }
}
