package tests;

import base.BaseTest;
import io.qameta.allure.*;
import listeners.AllureFailureListener;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pages.ProductPage;

@Epic("E-commerce Application")
@Feature("Product Review Functionality")
@Listeners(listeners.AllureFailureListener.class)

public class ProductReviewTest extends BaseTest {

    @Test(description = "Submit a product review successfully")
    @Story("User submits a product review")
    @Severity(SeverityLevel.CRITICAL)
    public void submitProductReviewTest() {
        ProductPage productPage = new ProductPage(driver);

        stepNavigateToProducts(productPage);
        stepVerifyAllProductsVisible(productPage);
        stepOpenFirstProductDetails(productPage);
        stepVerifyWriteReviewVisible(productPage);
        stepSubmitReview(productPage, "Test User", "testuser@example.com", "This is a test review.");
        stepVerifyReviewSubmitted(productPage);
    }

    @Step("Navigate to Products page")
    private void stepNavigateToProducts(ProductPage productPage) {
        productPage.navigateToProducts();
    }

    @Step("Verify ALL PRODUCTS page is visible")
    private void stepVerifyAllProductsVisible(ProductPage productPage) {
        productPage.verifyAllProductsVisible();
    }

    @Step("Open first product details")
    private void stepOpenFirstProductDetails(ProductPage productPage) {
        productPage.openFirstProductDetails();
    }

    @Step("Verify 'Write Your Review' section is visible")
    private void stepVerifyWriteReviewVisible(ProductPage productPage) {
        productPage.verifyWriteReviewVisible();
    }

    @Step("Submit review with Name: {name}, Email: {email}, Review: {review}")
    private void stepSubmitReview(ProductPage productPage, String name, String email, String review) {
        productPage.submitReview(name, email, review);
    }

    @Step("Verify success message 'Thank you for your review.'")
    private void stepVerifyReviewSubmitted(ProductPage productPage) {
        productPage.verifyReviewSubmitted();
    }
}
