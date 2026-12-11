package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {

    // variables
    private String url = "https://awesomeqa.com/ui/index.php?route=account/register";

    //driver
    WebDriver driver;

    //constructors
    public RegisterPage(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    private By firstNameField = By.xpath("//input[@name=\"firstname\"]");
    private By lastNameField = By.xpath("//input[@name=\"lastname\"]");
    private By emailField = By.xpath("//input[@name=\"email\"]");
    private By telephoneField = By.xpath("//input[@name=\"telephone\"]");
    private By passwordField = By.xpath("//input[@name=\"password\"]");
    private By confirmPasswordField = By.xpath("//input[@name=\"confirm\"]");
    private By agreeCheckBox = By.xpath("//input[@name=\"agree\"]");
    private By continueButton = By.xpath("//input[@value=\"Continue\"]");
    private By successMessage = By.xpath("//div[@id=\"content\"]/h1");

    //methods
    public void register(String firstName, String lastName, String email, String telephone, String password) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(firstNameField));
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(emailField).sendKeys(email);
        driver.findElement(telephoneField).sendKeys(telephone);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(confirmPasswordField).sendKeys(password);
        driver.findElement(agreeCheckBox).click();
        driver.findElement(continueButton).click();
    }

    public String getSuccessMessage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(successMessage));
        return driver.findElement(successMessage).getText();
    }

}