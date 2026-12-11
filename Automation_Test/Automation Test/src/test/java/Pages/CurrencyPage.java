package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CurrencyPage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=common/home";

    // 2. Constructor
    public CurrencyPage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By dropdown = By.cssSelector("#form-currency button.dropdown-toggle");
    private final By currentCurrency = By.cssSelector("#form-currency strong");
    private final By firstPrice = By.cssSelector(".product-thumb p.price");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void switchCurrency(String code) {
        click(dropdown);
        click(By.name(code));
    }

    public void waitForCurrency(String symbol) {
        wait.until(ExpectedConditions.textToBe(currentCurrency, symbol));
    }

    public String getCurrentCurrency() {
        return getText(currentCurrency);
    }

    public String getFirstProductPrice() {
        return getText(firstPrice);
    }
}
