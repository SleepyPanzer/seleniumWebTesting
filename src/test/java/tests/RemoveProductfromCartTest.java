package tests;

import base.BaseTest;
import io.qameta.allure.*;
import listeners.AllureFailureListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.CartPage;

@Epic("E-commerce Application")
@Feature("Shopping Cart Functionality")
@Listeners(listeners.AllureFailureListener.class)

public class RemoveProductfromCartTest extends BaseTest {

    @Test(description = "Add a product to cart and remove it successfully")
    @Story("User removes a product from cart")
    @Severity(SeverityLevel.CRITICAL)
    public void testRemoveProductFromCart() {
        HomePage homePage = new HomePage(driver);
        CartPage cartPage = new CartPage(driver);

        stepGoToHomePage(homePage);
        stepAddFirstProductToCart(homePage);
        stepGoToCart(homePage);
        stepVerifyCartHasProducts(cartPage, 1);
        stepRemoveFirstProduct(cartPage);
        stepVerifyCartHasProducts(cartPage, 0);
    }

    @Step("Navigate to Home page")
    private void stepGoToHomePage(HomePage homePage) {
        homePage.gotoHomePage();
    }

    @Step("Add first product to cart")
    private void stepAddFirstProductToCart(HomePage homePage) {
        homePage.addFirstProductToCart();
    }

    @Step("Go to Cart page")
    private void stepGoToCart(HomePage homePage) {
        homePage.goToCart();
    }

    @Step("Verify cart has {count} product(s)")
    private void stepVerifyCartHasProducts(CartPage cartPage, int count) {
        cartPage.verifyCartHasProducts(count);
    }

    @Step("Remove first product from cart")
    private void stepRemoveFirstProduct(CartPage cartPage) {
        cartPage.removeFirstProduct();
        try {
            Thread.sleep(2000); // temporary wait for cart update
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
