package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class BLoginFunctionality {
    WebDriver driver;

    public BLoginFunctionality(WebDriver driver) {
        this.driver = driver;
    }

    public void ValidLogin(String email, String password) {
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")))
                .sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-password")))
                .sendKeys(password);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.urlToBe("https://awesomeqa.com/ui/index.php?route=account/account"));
        Assert.assertEquals(driver.getCurrentUrl(), "https://awesomeqa.com/ui/index.php?route=account/account");


    }

    public void InValidLogin(String email, String password) {
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-email")))
                .sendKeys(email);
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-password")))
                .sendKeys(password);
        driver.findElement(By.cssSelector("input[value='Login']")).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.alert-danger")));
        Assert.assertFalse(
                driver.getCurrentUrl().contains("route=account/account"),
                "Login unexpectedly succeeded");


    }



















}
