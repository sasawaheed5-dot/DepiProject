package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BGiftCertificatePage {

    WebDriver driver;
    Duration timeout = Duration.ofSeconds(20);

    public BGiftCertificatePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement voucherHeader() {
        return driver.findElement(By.xpath("//a[contains(text(),'Use Gift Certificate')]"));
    }

    public WebElement voucherInput() {
        return driver.findElement(By.xpath("//input[@placeholder='Enter your gift certificate code here']"));
    }

    public WebElement voucherButton() {
        return driver.findElement(By.xpath("//input[@value='Apply Gift Certificate']"));
    }

    public WebElement voucherError() {
        return driver.findElement(By.xpath("//div[contains(@class,'alert-danger') and contains(.,'Gift Certificate is either invalid')]"));
    }

    public void openVoucherSection() {
        voucherHeader().click();
    }

    public void enterVoucher(String voucher) {
        voucherInput().sendKeys(voucher);
    }

    public void clickApplyVoucher() {
        voucherButton().click();
    }

    public void waitForVoucherInput() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Enter your gift certificate code here']")));
    }

    public void waitForVoucherError() {
        new WebDriverWait(driver, timeout).until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[contains(@class,'alert-danger') and contains(.,'Gift Certificate is either invalid')]")));
    }
}