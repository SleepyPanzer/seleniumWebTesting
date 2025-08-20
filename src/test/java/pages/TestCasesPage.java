package pages;

import org.openqa.selenium.WebDriver;

public class TestCasesPage {
    WebDriver driver;

    public TestCasesPage(WebDriver driver){
        this.driver = driver;
    }

    public boolean isTestCasesPageVisible() {
        return driver.getTitle().contains("Test Cases");
    }
}
