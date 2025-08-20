package base;

import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.time.Duration;

public class BaseTest {
    public static WebDriver driver;
    private final String BASE_URL = "https://automationexercise.com";

    @BeforeClass
    @Step("Set up Chrome driver and navigate to homepage")
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");                     // Headless mode
        options.addArguments("--disable-gpu");                  // Disable GPU
        options.addArguments("--no-sandbox");                   // Required in Docker/CI
        options.addArguments("--disable-dev-shm-usage");        // Avoid /dev/shm crash
        options.addArguments("--window-size=1920,1080");        // Set window size
        options.addArguments("--user-data-dir=/tmp/chrome-user-data-" + System.currentTimeMillis()); // Unique profile

        driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
    }

    @AfterClass
    @Step("Quit the driver")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
