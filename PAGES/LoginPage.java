import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

    WebDriver driver;

    // 1. Locators (Notice they are stored as variables at the top)
    private By usernameInput = By.id("username");
    private By passwordInput = By.id("password");
    private By loginButton = By.cssSelector("button[type='submit']");
    private By successMessage = By.id("flash");

    // 2. Constructor (Links the driver from the test to this page)
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // 3. Page Actions (Methods that do things on the page)
    public void enterUsername(String username) {
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    // A helper method that combines the steps for cleaner tests
    public void loginAs(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getSuccessMessage() {
        return driver.findElement(successMessage).getText();
    }
}