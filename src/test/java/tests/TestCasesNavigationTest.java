package tests;

import io.qameta.allure.*;
import listeners.AllureFailureListener;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.TestCasesPage;

@Epic("E-commerce Application")
@Feature("Navigation")
@Listeners(listeners.AllureFailureListener.class)

public class TestCasesNavigationTest {

    WebDriver driver;
    HomePage homePage;
    TestCasesPage testCasesPage;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://automationexercise.com");

        homePage = new HomePage(driver);
        testCasesPage = new TestCasesPage(driver);
    }

    @Test(description = "Verify user can navigate to Test Cases page from Home page")
    @Story("User clicks on 'Test Cases' and navigates successfully")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyNavigationToTestCases() {
        stepVerifyHomePageVisible();
        stepClickTestCases();
        stepVerifyTestCasesPageVisible();
    }

    @Step("Verify Home page is visible")
    private void stepVerifyHomePageVisible() {
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible!");
    }

    @Step("Click on 'Test Cases' button")
    private void stepClickTestCases() {
        homePage.clickTestCases();
    }

    @Step("Verify Test Cases page is visible")
    private void stepVerifyTestCasesPageVisible() {
        Assert.assertTrue(testCasesPage.isTestCasesPageVisible(), "Test Cases page is not visible!");
    }

    @AfterClass
    public void teardown() {
        driver.quit();
    }
}
