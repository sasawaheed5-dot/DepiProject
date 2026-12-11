package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class MO02UpdateCartQuantity extends TC11AddItemToCart {

    // 2. Constructor
    public MO02UpdateCartQuantity(WebDriver driver) {
        super(driver);
    }

    // 4. Actions & Getters
    public double getUnitPrice(String name) {
        return money(name, "./td[last()-1]");
    }

    public double getLineTotal(String name) {
        return money(name, "./td[last()]");
    }

    public void updateQuantity(String name, int newQuantity) {
        WebElement row = visible(productRow(name));
        WebElement input = row.findElement(quantityInput());
        input.clear();
        input.sendKeys(String.valueOf(newQuantity));
        row.findElement(By.cssSelector("button[type='submit']")).click();
        visible(By.cssSelector(".alert-success"));
    }

    private double money(String name, String cell) {
        String text = visible(productRow(name)).findElement(By.xpath(cell)).getText();
        return Double.parseDouble(text.replace("$", "").replace(",", ""));
    }
}
