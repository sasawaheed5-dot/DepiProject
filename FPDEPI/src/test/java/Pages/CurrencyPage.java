package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CurrencyPage {

    // variables
    private String url = "https://awesomeqa.com/ui/index.php?route=common/home";

    //driver
    WebDriver driver;

    //constructors
    public CurrencyPage(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    private By currencyDropdown = By.xpath("//form[@id=\"form-currency\"]//button[contains(@class,\"dropdown-toggle\")]");
    private By currentCurrency = By.xpath("//form[@id=\"form-currency\"]//strong");
    private By firstProductPrice = By.xpath("(//div[contains(@class,\"product-thumb\")]//p[contains(@class,\"price\")])[1]");

    //methods
    public void open() {
        driver.get(url);
    }

    public String getCurrentCurrency() {
        return driver.findElement(currentCurrency).getText();
    }

    public void switchCurrency(String code) {
        driver.findElement(currencyDropdown).click();
        By option = By.xpath("//button[@name=\"" + code + "\"]");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(option)).click();
    }

    public void waitForCurrency(String symbol) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.textToBe(currentCurrency, symbol));
    }

    public String getFirstProductPrice() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(firstProductPrice));
        return driver.findElement(firstProductPrice).getText();
    }

}