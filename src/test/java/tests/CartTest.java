package tests;

import base.BaseTest;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.HomePage;
import org.openqa.selenium.WebElement;

import java.util.List;

@Epic("E-commerce Application")
@Feature("Cart Functionality")
@Listeners(listeners.AllureFailureListener.class)

public class CartTest extends BaseTest {

    private HomePage homePage;
    private CartPage cartPage;

    @BeforeClass
    @Step("Initialize page objects")
    public void initPages() {
        homePage = new HomePage(driver);
        cartPage = new CartPage(driver);
    }

    @Test(description = "Verify adding and removing products from cart")
    @Story("Add product to cart and then remove it")
    @Severity(SeverityLevel.CRITICAL)
    public void verifyAddRemoveProductsFromCart() {
        stepVerifyHomePage();
        stepAddFirstProductToCart();
        stepGoToCartPage();
        stepVerifyCartPage();
        stepVerifyCartHasOneProduct();
        stepRemoveFirstProductFromCart();
        stepVerifyCartIsEmpty();
    }

    @Step("Verify home page is visible")
    private void stepVerifyHomePage() {
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible!");
    }

    @Step("Add first product to cart")
    private void stepAddFirstProductToCart() {
        homePage.addProductsToCart();
    }

    @Step("Navigate to Cart page")
    private void stepGoToCartPage() {
        homePage.goToCart();
    }

    @Step("Verify cart page is visible")
    private void stepVerifyCartPage() {
        Assert.assertTrue(cartPage.isCartPageVisible(), "Cart page is not visible!");
    }

    @Step("Verify cart has 1 product")
    private void stepVerifyCartHasOneProduct() {
        cartPage.verifyCartHasProducts(0);
    }

    @Step("Remove first product from cart")
    private void stepRemoveFirstProductFromCart() {
        List<WebElement> cartRows = cartPage.getCartRows();
        if (!cartRows.isEmpty()) {
            cartPage.removeFirstProduct();
        }
    }

    @Step("Verify cart is empty")
    private void stepVerifyCartIsEmpty() {
        Assert.assertEquals(cartPage.getCartProductCount(), 0, "Cart should be empty after removal");
    }
}
