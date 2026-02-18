package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {

    WebDriver driver;

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    By addToCart = By.id("add-to-cart-sauce-labs-backpack");
    By cartBadge = By.className("shopping_cart_badge");
    By menuBtn = By.id("react-burger-menu-btn");
    By logoutLink = By.id("logout_sidebar_link");

    public void addProduct() {
        driver.findElement(addToCart).click();
    }

    public String getCartCount() {
        return driver.findElement(cartBadge).getText();
    }

    public void logout() throws InterruptedException {
        driver.findElement(menuBtn).click();
        Thread.sleep(2000);
        driver.findElement(logoutLink).click();
    }
}