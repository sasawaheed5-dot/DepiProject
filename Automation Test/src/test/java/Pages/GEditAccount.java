package Pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class GEditAccount {
    WebDriver driver;
    public GEditAccount(WebDriver driver) {this.driver = driver;}

    public void EditAccount(String firstName, String lastName, String email, String telephone){
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/edit");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement first = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-firstname")));
        first.clear();
        first.sendKeys(firstName);

        WebElement last = driver.findElement(By.id("input-lastname"));
        last.clear();
        last.sendKeys(lastName);

        WebElement mail = driver.findElement(By.id("input-email"));
        mail.clear();
        mail.sendKeys(email);

        WebElement phone = driver.findElement(By.id("input-telephone"));
        phone.clear();
        phone.sendKeys(telephone);
        driver.findElement(By.cssSelector("input[value='Continue']")).click();
        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div[class='alert alert-success alert-dismissible']"))).isDisplayed(), "Edit Account failed");

    }














}
