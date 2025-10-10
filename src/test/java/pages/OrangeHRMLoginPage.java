package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrangeHRMLoginPage {

    WebDriver driver;
    WebDriverUtils utils;

    // 🔹 Locators
    private By usernameField = By.name("username");
    private By passwordField = By.name("password");
    private By loginButton = By.xpath("//button[@type='submit']");
    private By dashboardHeader = By.xpath("//h6[text()='Dashboard']");

    // 🔹 Constructor
    public OrangeHRMLoginPage(WebDriver driver) {
        this.driver = driver;
        this.utils = new WebDriverUtils(driver);
    }

    // 🔹 Page Actions (Methods)
    public void enterUsername(String username) {
        utils.type(usernameField, username);
    }

    public void enterPassword(String password) {
        utils.type(passwordField, password);
    }

    public void clickLogin() {
        utils.click(loginButton);
    }

    public boolean isDashboardDisplayed() {
        return utils.isDisplayed(dashboardHeader);
    }

    // 🔹 Combined method for convenience
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }
}
