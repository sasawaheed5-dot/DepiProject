package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DReviewPage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=product/product&path=24&product_id=40";

    // 2. Constructor
    public DReviewPage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By reviewsTab = By.cssSelector("a[href='#tab-review']");
    private final By nameInput = By.xpath("//textarea/ancestor::form//input[@type='text']");
    private final By reviewText = By.xpath("//textarea");
    private final By ratingFive = By.xpath("//input[@type='radio' and @value='5']");
    private final By continueButton = By.xpath("//button[text()='Continue']");
    private final By errorAlert = By.cssSelector("div.alert-danger");
    private final By successAlert = By.cssSelector("div.alert-success");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void openReviewsTab() {
        click(reviewsTab);
    }

    public void submitReview(String name, String review) {
        type(nameInput, name);
        type(reviewText, review);
        click(ratingFive);
        click(continueButton);
    }

    public String getErrorMessage() {
        return getText(errorAlert);
    }

    public String getSuccessMessage() {
        return getText(successAlert);
    }
}
