package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class FContactUs {
    WebDriver driver;

    public FContactUs(WebDriver driver) {
        this.driver = driver;
    }

    public void ContactUs(String name, String email, String message){
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=information/contact");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-name")))
                .sendKeys(name);
        driver.findElement(By.id("input-email")).sendKeys(email);
        driver.findElement(By.id("input-enquiry")).sendKeys(message);
        driver.findElement(By.cssSelector("input[value='Submit']")).click();
        wait.until(ExpectedConditions.urlContains("contact/success"));
        Assert.assertTrue(driver.getCurrentUrl().contains("contact/success"), "Contact Us form submission failed.");





    }



}
