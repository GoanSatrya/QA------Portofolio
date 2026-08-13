import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SauceInventoryPage {
    WebDriver driver;

    // Locators
    private By pageTitle = By.cssSelector(".title");
    private By backpackAddToCartBtn = By.id("add-to-cart-sauce-labs-backpack");
    private By shoppingCartBadge = By.className("shopping_cart_badge");

    public SauceInventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public boolean isPageTitleDisplayed() {
        return driver.findElement(pageTitle).isDisplayed();
    }

    public void addBackpackToCart() {
        driver.findElement(backpackAddToCartBtn).click();
    }

    public String getCartItemCount() {
        return driver.findElement(shoppingCartBadge).getText();
    }
}