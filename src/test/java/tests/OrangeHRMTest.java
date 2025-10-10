package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;
import pages.OrangeHRMLoginPage;

import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;

public class OrangeHRMTest {

    WebDriver driver;
    OrangeHRMLoginPage loginPage;
    String appUrl = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
    String username = "Admin";
    String password = "admin123";

    String bsUsername = "maheshch_ISACel";
    String bsAccessKey = "JGadFjy9SFJcrUCWhfhJ";

    // 🧭 Run Mode: Change this only!
    String runMode = "browserstack"; // "local" or "browserstack"

    @Parameters({"browser", "os", "osVersion"})
    @BeforeMethod
    public void setUp(String browser, String os, String osVersion) throws Exception {
        String buildName = "Build-" + new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
        System.out.println("Running BrowserStack Build: " + buildName);
        if (runMode.equalsIgnoreCase("browserstack")) {
            // --- BrowserStack setup ---
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("browserName", browser);
            caps.setCapability("browserVersion", "latest");

            HashMap<String, Object> bstackOptions = new HashMap<>();
            bstackOptions.put("os", os);
            bstackOptions.put("osVersion", osVersion);
            bstackOptions.put("projectName", "OrangeHRM RunMode Browser Test");
            bstackOptions.put("buildName", buildName);
            bstackOptions.put("sessionName", browser + " on " + os);
            bstackOptions.put("local", "false");

            caps.setCapability("bstack:options", bstackOptions);

            driver = new RemoteWebDriver(
                    new URL("https://" + bsUsername + ":" + bsAccessKey + "@hub-cloud.browserstack.com/wd/hub"),
                    caps
            );

        } else {
            // --- Local setup ---
            switch (browser.toLowerCase()) {
                case "chrome":
                    WebDriverManager.chromedriver().setup();
                    driver = new ChromeDriver();
                    break;
                case "firefox":
                    WebDriverManager.firefoxdriver().setup();
                    driver = new FirefoxDriver();
                    break;
                case "edge":
                    WebDriverManager.edgedriver().setup();
                    driver = new EdgeDriver();
                    break;
                default:
                    throw new IllegalArgumentException("Invalid browser: " + browser);
            }
        }

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();
        driver.get(appUrl);
        loginPage = new OrangeHRMLoginPage(driver);
    }

    @Test
    public void loginTest() {
        loginPage.login(username, password);
        Assert.assertTrue(loginPage.isDashboardDisplayed(), "Dashboard is not displayed!");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
