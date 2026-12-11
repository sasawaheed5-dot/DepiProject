package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class ARegistration_Functionality {
WebDriver driver;

    public ARegistration_Functionality(WebDriver driver) {
        this.driver = driver;
    }

    public void ValidRegistration(String firstname,String lastname,String email,String telephone,String password,String Password_Confirm){
       // YourPersonalDetails
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/register");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-firstname")))
                .sendKeys(firstname);


        //driver.findElement(By.id("input-firstname")).sendKeys(firstname);
        driver.findElement(By.id("input-lastname")).sendKeys(lastname);
        driver.findElement(By.id("input-email")).sendKeys(email);
        driver.findElement(By.id("input-telephone")).sendKeys(telephone);

        // Your Password
        driver.findElement(By.id("input-password")).sendKeys(password);
        driver.findElement(By.id("input-confirm")).sendKeys(Password_Confirm);

        // Newsletter
        driver.findElement(By.name("newsletter")).click();

        // Agree to Privacy Policy
        driver.findElement(By.name("agree")).click();

        // Click Continue button
        driver.findElement(By.cssSelector("input[type='submit'][value='Continue']")).click();

        // Verify Registration (wait for the redirect)
        wait.until(ExpectedConditions.urlContains("route=account/success"));
        Assert.assertTrue(driver.getCurrentUrl().contains("route=account/success"), "Registration failed");

    }

    public void InValidRegistration(String firstname,String lastname,String email,String telephone,String password,String Password_Confirm){
        // YourPersonalDetails
        driver.navigate().to("https://awesomeqa.com/ui/index.php?route=account/register");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("input-firstname")))
                .sendKeys(firstname);

        driver.findElement(By.id("input-lastname")).sendKeys(lastname);
        driver.findElement(By.id("input-email")).sendKeys(email);
        driver.findElement(By.id("input-telephone")).sendKeys(telephone);

        // Your Password
        driver.findElement(By.id("input-password")).sendKeys(password);
        driver.findElement(By.id("input-confirm")).sendKeys(Password_Confirm);

        // Newsletter
        driver.findElement(By.name("newsletter")).click();

        // Agree to Privacy Policy
        driver.findElement(By.name("agree")).click();

        // Click Continue button
        driver.findElement(By.cssSelector("input[type='submit'][value='Continue']")).click();

        // Verify the error is shown (wait for the server response) and no account was created
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("div.text-danger, div.alert-danger")));
        Assert.assertFalse(driver.getCurrentUrl().contains("route=account/success"),
                "Registration unexpectedly succeeded");

    }







}
