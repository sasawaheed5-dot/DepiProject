package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class InformationPage {

    // variables
    private String url = "https://awesomeqa.com/ui/index.php?route=common/home";

    //driver
    WebDriver driver;

    //constructors
    public InformationPage(WebDriver driver) {
        this.driver = driver;
    }

    //locators
    private By heading = By.xpath("//div[@id=\"content\"]/*[self::h1 or self::h2][1]");
    private By contentLinks = By.xpath("//div[@id=\"content\"]//a");
    private By logo = By.xpath("//div[@id=\"logo\"]//a");

    //methods
    public void open() {
        driver.get(url);
    }

    public void clickFooterLink(String linkText) {
        By link = By.xpath("//footer//a[normalize-space(text())=\"" + linkText + "\"]");
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(link)).click();
    }

    public String getHeading() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(heading));
        return driver.findElement(heading).getText();
    }

    public int getContentLinksCount() {
        return driver.findElements(contentLinks).size();
    }

    public void clickLogo() {
        driver.findElement(logo).click();
    }

    public boolean isHomePageDisplayed() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(10))
                    .until(ExpectedConditions.urlContains("common/home"));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

}