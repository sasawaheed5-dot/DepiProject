package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class DChangePassword {
    WebDriver driver;


    public DChangePassword(WebDriver driver) {
        this.driver = driver;
    }


    public void changePassword(String password, String Password_Confirm) {
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/password");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-password")))
                .sendKeys(password);
        driver.findElement(By.id("input-confirm")).sendKeys(Password_Confirm);
        driver.findElement(By.xpath("//input[@type='submit']")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.alert.alert-success"))).isDisplayed());



    }
}





















