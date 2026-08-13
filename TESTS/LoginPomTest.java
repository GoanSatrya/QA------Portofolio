import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginPomTest extends BaseTest {

    @Test
    public void testLoginUsingPOM() {
        // 1. Go to the website
        driver.get("https://the-internet.herokuapp.com/login");

        // 2. Instantiate the Page Object
        LoginPage loginPage = new LoginPage(driver);

        // 3. Perform the actions using our clean POM methods
        loginPage.loginAs("tomsmith", "SuperSecretPassword!");

        // 4. Assert the result
        String actualMessage = loginPage.getSuccessMessage();
        Assert.assertTrue(actualMessage.contains("logged into"), "Login failed!");
    }
}