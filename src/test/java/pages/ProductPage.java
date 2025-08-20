package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import static org.testng.Assert.*;

public class ProductPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // 🔹 Navigation
    @FindBy(xpath = "//a[contains(text(),'Products')]")
    private WebElement productsLink;

    // 🔹 Search
    @FindBy(xpath = "//input[@id='search_product']")
    private WebElement searchInput;

    @FindBy(xpath = "//button[@id='submit_search']")
    private WebElement searchButton;

    @FindBy(xpath = "//h2[contains(text(),'Searched Products')]")
    private WebElement searchedProductsHeading;

    @FindBy(css = ".productinfo.text-center p")
    private List<WebElement> productNames;

    @FindBy(xpath = "//h2[contains(text(),'All Products')]")
    private WebElement allProductsHeading;

    // 🔹 Cart
    @FindBy(xpath = "//a[contains(text(),'View Cart')]")
    private WebElement viewCartLink;

    @FindBy(css = "#cart_info tbody tr")
    private List<WebElement> cartRows;

    // 🔹 Review
    @FindBy(id = "name")
    private WebElement nameField;

    @FindBy(id = "email")
    private WebElement emailField;

    @FindBy(id = "review")
    private WebElement reviewField;

    @FindBy(id = "button-review")
    private WebElement submitReviewButton;

    @FindBy(xpath = "//*[contains(text(),'Thank you for your review')]")
    private WebElement reviewSuccessMsg;

    @FindBy(xpath = "//a[contains(text(),'Write Your Review')]")
    private WebElement writeReviewLink;

    // 🔹 Add to Cart
    @FindBy(xpath = "(//div[@class='overlay-content']//a[contains(text(),'Add to cart')])[1]")
    private WebElement firstAddToCartBtn;

    @FindBy(xpath = "(//div[@class='overlay-content']//a[contains(text(),'Add to cart')])[2]")
    private WebElement secondAddToCartBtn;

    @FindBy(xpath = "//button[contains(text(),'Continue Shopping')]")
    private WebElement continueShoppingBtn;

    @FindBy(css = ".product-image-wrapper a[href*='product_details']") // adjust if needed
    private List<WebElement> viewProductButtons;
    @FindBy(css = "div.alert-success.alert")
    private WebElement successMessage;


    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // 🔹 Actions
    public void navigateToHome() {
        driver.get("https://automationexercise.com/");
    }

    public void navigateToProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(productsLink)).click();
    }

    public void addFirstProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(firstAddToCartBtn)).click();
    }

    public void continueShopping() {
        wait.until(ExpectedConditions.elementToBeClickable(continueShoppingBtn)).click();
    }

    public void addSecondProductToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(secondAddToCartBtn)).click();
    }

    public void goToCart() {
        wait.until(ExpectedConditions.elementToBeClickable(viewCartLink)).click();
        assertTrue(driver.getCurrentUrl().contains("cart"), "Not navigated to cart page");
    }

    public void searchProduct(String name) {
        wait.until(ExpectedConditions.visibilityOf(searchInput)).clear();
        searchInput.sendKeys(name);
        searchButton.click();
    }

    public void verifySearchedProductsContain(String text) {
        wait.until(ExpectedConditions.visibilityOf(searchedProductsHeading));
        assertTrue(productNames.size() > 0, "No products found");

        for (WebElement product : productNames) {
            assertTrue(product.getText().toLowerCase().contains(text.toLowerCase()),
                    "Product name does not contain: " + text);
        }
    }

    public void verifyCartHasProducts(int expectedCount) {
        try {
            // Wait until the cart table rows are visible
            List<WebElement> rows = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.xpath("//table[@id='cart_info_table']//tr[contains(@class,'cart_item')]")
            ));

            int actualCount = rows.size();
            assertEquals(actualCount, expectedCount, "Cart product count mismatch");
            System.out.println("Cart has " + actualCount + " products as expected.");
        } catch (TimeoutException e) {
            throw new AssertionError("Cart rows did not appear in time", e);
        }
    }


    public void openFirstProductDetails() {
        WebElement firstProduct = driver.findElement(By.cssSelector(".product-image-wrapper a[href*='product_details']"));

        // Scroll into view
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", firstProduct);

        // Wait until clickable
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(firstProduct));

        // Click via JS to bypass overlay
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", firstProduct);
    }


    public void verifyWriteReviewVisible() {
        wait.until(ExpectedConditions.visibilityOf(writeReviewLink));
        assertTrue(writeReviewLink.isDisplayed(), "Write Review link not visible");
    }

    public void submitReview(String name, String email, String review) {
        wait.until(ExpectedConditions.visibilityOf(nameField)).sendKeys(name);
        emailField.sendKeys(email);
        reviewField.sendKeys(review);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitReviewButton);
        wait.until(ExpectedConditions.elementToBeClickable(submitReviewButton));
        submitReviewButton.click();
        wait.until(ExpectedConditions.visibilityOf(successMessage));
    }

    public void verifyReviewSubmitted() {
        wait.until(ExpectedConditions.visibilityOf(reviewSuccessMsg));
        assertTrue(reviewSuccessMsg.isDisplayed(), "Review success message not visible");
    }

    public void verifyAllProductsVisible() {
        wait.until(ExpectedConditions.visibilityOf(allProductsHeading));
        assertTrue(allProductsHeading.isDisplayed(), "All Products heading not visible");
    }
}
