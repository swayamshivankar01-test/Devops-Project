package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    private final WebDriver driver;

    private final By title = By.cssSelector(".title");
    private final By backpackAddButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By cartButton = By.cssSelector(".shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return driver.findElement(title).getText();
    }

    public void addBackpackToCart() {
        driver.findElement(backpackAddButton).click();
    }

    public void openCart() {
        driver.findElement(cartButton).click();
    }
}
