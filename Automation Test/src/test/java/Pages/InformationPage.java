package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InformationPage extends BasePage {

    // 1. Variables
    private final String url = "https://awesomeqa.com/ui/index.php?route=common/home";

    // 2. Constructor
    public InformationPage(WebDriver driver) {
        super(driver);
    }

    // 3. Locators
    private final By contentLinks = By.cssSelector("#content a");
    private final By logo = By.cssSelector("#logo a");
    private final By heading = By.xpath("//div[@id='content']/*[self::h1 or self::h2][1]");

    // 4. Actions & Getters
    public void open() {
        driver.get(url);
    }

    public void clickFooterLink(String text) {
        click(By.xpath("//footer//a[normalize-space(text())='" + text + "']"));
    }

    public void clickLogo() {
        click(logo);
    }

    public String getHeading() {
        return getText(heading);
    }

    public int getContentLinksCount() {
        return driver.findElements(contentLinks).size();
    }

    public boolean isHomePageDisplayed() {
        return urlHas("common/home");
    }
}
