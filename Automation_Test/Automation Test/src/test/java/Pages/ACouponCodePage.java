package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ACouponCodePage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=checkout/cart";

    // 2. Constructor
    public ACouponCodePage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By addToCartButton = By.xpath("//button[text()='Add to Cart']");
    private final By successAlert = By.cssSelector("div.alert-success");
    private final By couponHeader = By.partialLinkText("Use Coupon Code");
    private final By couponInput = By.cssSelector("input[placeholder='Enter your coupon here']");
    private final By couponButton = By.cssSelector("input[value='Apply Coupon']");
    private final By couponError = By.xpath("//div[contains(@class,'alert-danger') and contains(.,'Coupon is either invalid')]");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void openProduct() {
        driver.get("https://awesomeqa.com/ui/index.php?route=product/product&path=24&product_id=40");
    }

    public void addToCart() {
        click(addToCartButton);
        visible(successAlert);
    }

    public void applyCoupon(String coupon) {
        click(couponHeader);
        type(couponInput, coupon);
        click(couponButton);
    }

    public String getCouponError() {
        return getText(couponError);
    }
}
