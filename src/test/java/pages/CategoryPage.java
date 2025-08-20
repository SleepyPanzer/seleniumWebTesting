package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class CategoryPage {
    private WebDriver driver;

    @FindBy(xpath = "//h2[contains(text(),'Women - Dress Products')]")
    private WebElement womenDressHeading;

    public CategoryPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void verifyWomenDressProductsVisible() {
        Assert.assertTrue(womenDressHeading.isDisplayed(), "Women - Dress Products heading is not visible");
    }
}
