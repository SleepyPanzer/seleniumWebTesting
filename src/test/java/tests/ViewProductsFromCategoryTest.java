package tests;

import base.BaseTest;
import io.qameta.allure.*;
import listeners.AllureFailureListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CategoryPage;

@Epic("E-commerce Application")
@Feature("Categories")
@Listeners(listeners.AllureFailureListener.class)

public class ViewProductsFromCategoryTest extends BaseTest {

    @Test(description = "Viewing Products From The Categories")
    @Story("User navigates to a category and views products")
    @Severity(SeverityLevel.NORMAL)
    public void testViewingProductsFromCategories() {
        HomePage homePage = new HomePage(driver);
        CategoryPage categoryPage = new CategoryPage(driver);

        stepVerifyCategoriesVisible(homePage);
        stepOpenWomenDressCategory(homePage);
        stepVerifyWomenDressProductsVisible(categoryPage);
    }

    @Step("Verify categories section is visible")
    private void stepVerifyCategoriesVisible(HomePage homePage) {
        homePage.verifyCategoryVisible();
    }

    @Step("Open Women > Dress category")
    private void stepOpenWomenDressCategory(HomePage homePage) {
        homePage.openWomenDressCategory();
    }

    @Step("Verify Women Dress Products heading is visible")
    private void stepVerifyWomenDressProductsVisible(CategoryPage categoryPage) {
        categoryPage.verifyWomenDressProductsVisible();
    }
}
