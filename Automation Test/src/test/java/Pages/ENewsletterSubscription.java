package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ENewsletterSubscription {
    WebDriver driver;

    public ENewsletterSubscription(WebDriver driver) {
        this.driver = driver;
    }

    public void NewsletterSubscriptionYes (){
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/newsletter");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[name='newsletter'][value='1']"))).click();
        driver.findElement(By.cssSelector("input[value='Continue']")).click();

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.alert.alert-success"))).isDisplayed());



    }
    public void NewsletterSubscriptionNo (){
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/newsletter");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("input[name='newsletter'][value='0']"))).click();
        driver.findElement(By.cssSelector("input[value='Continue']")).click();

        Assert.assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.alert.alert-success"))).isDisplayed());


    }


}
