package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ACouponCodePage {

    WebDriver driver;
    Duration timeout = Duration.ofSeconds(20);

    public ACouponCodePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement addToCartButton() {
        return driver.findElement(By.xpath("//button[text()='Add to Cart']"));
    }

    public WebElement couponHeader() {
        return driver.findElement(By.xpath("//a[contains(text(),'Use Coupon Code')]"));
    }

    public WebElement couponInput() {
        return driver.findElement(By.xpath("//input[@placeholder='Enter your coupon here']"));
    }

    public WebElement couponButton() {
        return driver.findElement(By.xpath("//input[@value='Apply Coupon']"));
    }

    public WebElement couponError() {
        return driver.findElement(By.xpath("//div[contains(@class,'alert-danger') and contains(.,'Coupon is either invalid')]"));
    }

    public void clickAddToCart() {
        addToCartButton().click();
    }

    public void openCouponSection() {
        couponHeader().click();
    }

    public void enterCoupon(String coupon) {
        couponInput().sendKeys(coupon);
    }

    public void clickApplyCoupon() {
        couponButton().click();
    }

    public void waitForAddToCart() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Add to Cart']")));
    }

    public void waitForSuccessAlert() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-success')]")));
    }

    public void waitForCouponHeader() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Use Coupon Code')]")));
    }

    public void waitForCouponInput() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter your coupon here']")));
    }

    public void waitForCouponError() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-danger') and contains(.,'Coupon is either invalid')]")));
    }
}