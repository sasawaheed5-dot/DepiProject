package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BGiftCertificatePage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=checkout/cart";

    // 2. Constructor
    public BGiftCertificatePage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By header = By.partialLinkText("Use Gift Certificate");
    private final By input = By.cssSelector("input[placeholder='Enter your gift certificate code here']");
    private final By button = By.cssSelector("input[value='Apply Gift Certificate']");
    private final By error = By.xpath("//div[contains(@class,'alert-danger') and contains(.,'Gift Certificate is either invalid')]");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void applyVoucher(String voucher) {
        click(header);
        type(input, voucher);
        click(button);
    }

    public String getVoucherError() {
        return getText(error);
    }
}
