package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {
    private final WebDriver driver;

    private final By checkoutButton = By.id("checkout");
    private final By itemLabel = By.cssSelector(".inventory_item_name");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getItemName() {
        return driver.findElement(itemLabel).getText();
    }

    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }
}
