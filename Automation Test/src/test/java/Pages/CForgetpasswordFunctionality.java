package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class CForgetpasswordFunctionality {
    WebDriver driver;

    public CForgetpasswordFunctionality(WebDriver driver) {
        this.driver = driver;
    }

    public void Forgetpassword(String email) {
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/forgotten");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")))
                .sendKeys(email);
        driver.findElement(By.cssSelector("input[value='Continue']")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class='alert alert-success alert-dismissible']"))).isDisplayed(), "Forget password failed");

    }







}
