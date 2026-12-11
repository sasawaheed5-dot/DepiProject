package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class DReviewPage {

    WebDriver driver;

    public DReviewPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement reviewsTab() {
        return driver.findElement(By.xpath("//a[@href='#tab-review']"));
    }

    public WebElement nameInput() {
        return driver.findElement(By.xpath("//textarea/ancestor::form//input[@type='text']"));
    }

    public WebElement reviewText() {
        return driver.findElement(By.xpath("//textarea"));
    }

    public WebElement ratingFive() {
        return driver.findElement(By.xpath("//input[@type='radio' and @value='5']"));
    }

    public WebElement continueButton() {
        return driver.findElement(By.xpath("//button[text()='Continue']"));
    }

    public WebElement reviewError() {
        return driver.findElement(By.xpath("//div[contains(@class,'alert-danger')]"));
    }

    public WebElement reviewSuccess() {
        return driver.findElement(By.xpath("//div[contains(@class,'alert-success')]"));
    }

    public void openReviewsTab() {
        reviewsTab().click();
    }

    public void enterName(String name) {
        nameInput().sendKeys(name);
    }

    public void enterReview(String review) {
        reviewText().sendKeys(review);
    }

    public void clickRatingFive() {
        ratingFive().click();
    }

    public void clickContinue() {
        continueButton().click();
    }
}