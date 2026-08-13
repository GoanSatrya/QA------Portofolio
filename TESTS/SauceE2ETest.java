import org.testng.Assert;
import org.testng.annotations.Test;

public class SauceE2ETest extends BaseTest {

    @Test
    public void testValidLogin() {
        driver.get("https://www.saucedemo.com/");
        SauceLoginPage loginPage = new SauceLoginPage(driver);
        
        loginPage.login("standard_user", "secret_sauce");
        
        SauceInventoryPage inventoryPage = new SauceInventoryPage(driver);
        Assert.assertTrue(inventoryPage.isPageTitleDisplayed(), "Inventory page title was not displayed!");
    }

    @Test
    public void testLockedOutUser() {
        driver.get("https://www.saucedemo.com/");
        SauceLoginPage loginPage = new SauceLoginPage(driver);
        
        loginPage.login("locked_out_user", "secret_sauce");
        
        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("locked out"), "Expected locked out error message not found!");
    }

    @Test
    public void testAddToCart() {
        driver.get("https://www.saucedemo.com/");
        
        // 1. Login
        SauceLoginPage loginPage = new SauceLoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
        
        // 2. Add Item to Cart
        SauceInventoryPage inventoryPage = new SauceInventoryPage(driver);
        inventoryPage.addBackpackToCart();
        
        // 3. Verify Cart Badge
        String count = inventoryPage.getCartItemCount();
        Assert.assertEquals(count, "1", "Cart count should be 1!");
    }
}