package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CEstimateShippingPage {

    WebDriver driver;
    Duration timeout = Duration.ofSeconds(20);

    public CEstimateShippingPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement shippingHeader() {
        return driver.findElement(By.xpath("//a[contains(text(),'Estimate Shipping')]"));
    }

    public WebElement caerphilly() {
        return driver.findElement(By.xpath("//option[text()='Caerphilly']"));
    }

    public WebElement postCode() {
        return driver.findElement(By.xpath("//input[@placeholder='Post Code']"));
    }

    public WebElement getQuotesButton() {
        return driver.findElement(By.xpath("//button[text()='Get Quotes']"));
    }

    public WebElement flatRateRadio() {
        return driver.findElement(By.xpath("//input[@value='flat.flat']"));
    }

    public WebElement applyShippingButton() {
        return driver.findElement(By.xpath("//input[@value='Apply Shipping']"));
    }

    public WebElement shippingSuccess() {
        return driver.findElement(By.xpath("//div[contains(@class,'alert-success')]"));
    }

    public void openShippingSection() {
        shippingHeader().click();
    }

    public void selectCaerphilly() {
        caerphilly().click();
    }

    public void enterPostCode(String code) {
        postCode().sendKeys(code);
    }

    public void clickGetQuotes() {
        getQuotesButton().click();
    }

    public void selectFlatRate() {
        flatRateRadio().click();
    }

    public void clickApplyShipping() {
        applyShippingButton().click();
    }

    public void waitForCaerphilly() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.elementToBeClickable(By.xpath("//option[text()='Caerphilly']")));
    }

    public void waitForFlatRate() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@value='flat.flat']")));
    }

    public void waitForSuccessAlert() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-success')]")));
    }
}