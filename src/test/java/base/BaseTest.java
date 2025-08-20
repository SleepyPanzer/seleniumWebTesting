package base;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import java.util.Comparator;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.*;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    public static WebDriver driver;
    private final String BASE_URL = "https://automationexercise.com";
    private String userDataDir;

    @BeforeClass
    @Step("Set up Chrome driver and navigate to homepage")
    public void setUp() throws IOException {
        ChromeOptions options = new ChromeOptions();

        // Headless toggle via system property (default: true)
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        if (headless) options.addArguments("--headless");

        options.addArguments("--disable-gpu");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        // Unique user data dir for parallel runs
        userDataDir = "/tmp/chrome-user-data-" + System.currentTimeMillis();
        options.addArguments("--user-data-dir=" + userDataDir);

        // Optional: set download directory
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("download.default_directory", "/tmp/downloads");
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        // Timeouts
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.manage().window().maximize();

        // Navigate to base URL
        driver.get(BASE_URL);
    }

    @AfterMethod
    public void takeScreenshotOnFailure(ITestResult result) {
        if (ITestResult.FAILURE == result.getStatus() && driver != null) {
            try {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                Allure.addAttachment("Failure Screenshot", new ByteArrayInputStream(screenshot));
            } catch (Exception e) {
                System.err.println("Failed to capture screenshot: " + e.getMessage());
            }
        }
    }

    @AfterClass
    @Step("Quit the driver and clean up temporary profiles")
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }

        // Clean up temporary user-data directory
        if (userDataDir != null) {
            try {
                Path dir = Paths.get(userDataDir);
                if (Files.exists(dir)) {
                    Files.walk(dir)
                            .sorted(Comparator.reverseOrder())
                            .map(Path::toFile)
                            .forEach(java.io.File::delete);
                }
            } catch (IOException e) {
                System.err.println("Failed to delete temporary Chrome profile: " + e.getMessage());
            }
        }
    }
}
