package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;
import java.util.stream.Collectors;

public class SearchPage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=common/home";

    // 2. Constructor
    public SearchPage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By searchField = By.name("search");
    private final By searchButton = By.cssSelector("#search button");
    private final By productNames = By.cssSelector(".product-thumb h4 a");
    private final By heading = By.xpath("//div[@id='content']/*[self::h1 or self::h2][1]");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void search(String keyword) {
        type(searchField, keyword);
        click(searchButton);
        wait.until(ExpectedConditions.urlContains("product/search"));
    }

    public String getHeading() {
        return getText(heading);
    }

    public List<String> getProductNames() {
        return driver.findElements(productNames).stream().map(WebElement::getText).collect(Collectors.toList());
    }
}
