package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CEstimateShippingPage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=checkout/cart";

    // 2. Constructor
    public CEstimateShippingPage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By header = By.partialLinkText("Estimate Shipping");
    private final By caerphilly = By.xpath("//option[text()='Caerphilly']");
    private final By postCode = By.cssSelector("input[placeholder='Post Code']");
    private final By quotesButton = By.xpath("//button[text()='Get Quotes']");
    private final By flatRate = By.cssSelector("input[value='flat.flat']");
    private final By applyButton = By.cssSelector("input[value='Apply Shipping']");
    private final By successAlert = By.cssSelector("div.alert-success");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void getQuotes(String code) {
        click(header);
        click(caerphilly);
        type(postCode, code);
        click(quotesButton);
    }

    public void applyFlatRate() {
        click(flatRate);
        click(applyButton);
    }

    public String getSuccessMessage() {
        return getText(successAlert);
    }
}
