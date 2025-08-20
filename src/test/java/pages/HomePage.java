package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;

    // Locators
    @FindBy(xpath = "//a[contains(text(),'Products')]")
    private WebElement productLink;

    @FindBy(xpath = "//a[contains(text(),'Cart')]")
    private WebElement cartPageLink;

    @FindBy(xpath = "//h2[contains(text(),'Category')]")
    private WebElement categoriesHeading;

    @FindBy(xpath = "//a[@href='#Women']")
    private WebElement womenCategory;

    @FindBy(xpath = "//div[@id='Women']//a[@href='/category_products/1']")
    private WebElement subCategoryDress;

    @FindBy(xpath = "//h2[contains(text(),'recommended items')]")
    private WebElement recommendedItemsTitle;

    @FindBy(css = ".item.active .productinfo .btn")
    private WebElement recommendedItemAddCartBtn;

    @FindBy(xpath = "//a[contains(text(),'View Cart')]")
    private WebElement viewCartLink;

    @FindBy(xpath = "//div[@class='product-image-wrapper'][1]")
    private WebElement firstProduct;

    @FindBy(xpath = "//div[@class='overlay-content']//a[contains(text(),'Add to cart')]")
    private WebElement overlayAddToCartBtn;

    @FindBy(xpath = "//button[contains(text(),'Continue Shopping')]")
    private WebElement continueShoppingButton;

    @FindBy(xpath = "//a[contains(text(),'Cart')]")
    private WebElement cartButton;

    @FindBy(xpath = "//a[text()=' Test Cases']")
    private WebElement testCasesButton;

    @FindBy(xpath = "(//a[text()='Add to cart'])[2]") // second product
    private WebElement secondProductAddToCart;

    @FindBy(css = ".modal-content")  // The modal that appears after adding a product
    private WebElement cartModal;
    private WebDriverWait wait;


    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));


    }

    // Actions
    public void clickProducts() {
        productLink.click();
    }

    public void verifyCategoryVisible() {
        Assert.assertTrue(categoriesHeading.isDisplayed(), "Category heading is not visible");
    }

    public void addRecommendedItemToCart() {
        recommendedItemAddCartBtn.click();
        viewCartLink.click();
    }

    public void addFirstProductToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        Actions actions = new Actions(driver);

        // Hover over the first product
        actions.moveToElement(firstProduct).perform();

        // Find the Add to cart button
        WebElement addToCartBtn = wait.until(ExpectedConditions.elementToBeClickable(
                firstProduct.findElement(By.xpath(".//a[contains(text(),'Add to cart')]"))
        ));

        try {
            addToCartBtn.click();
        } catch (Exception e) {
            // If blocked by iframe, use JS click
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", addToCartBtn);
        }

        // Wait for modal to appear
        wait.until(ExpectedConditions.visibilityOf(cartModal));

        // Click 'View Cart'
        try {
            WebElement viewCartInModal = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector(".modal-content a[href='/view_cart']")
            ));
            viewCartInModal.click();
        } catch (TimeoutException e) {
            WebElement viewCartInModal = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//div[@class='modal-content']//a[contains(@href, 'view_cart')]")
            ));
            viewCartInModal.click();
        }
    }



    public void goToCart() {
        cartButton.click();
    }

    public void openWomenDressCategory() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click to expand the accordion if not already expanded
        if (!womenCategory.getAttribute("class").contains("active")) {
            womenCategory.click();
        }

        // Wait until Dress subcategory is clickable
        wait.until(ExpectedConditions.elementToBeClickable(subCategoryDress)).click();
    }


    public void gotoHomePage() {
        driver.get("https://automationexercise.com/");
        Assert.assertTrue(productLink.isDisplayed(), "Home Page not loaded correctly");
    }
    public boolean isHomePageVisible() {
        return driver.getTitle().contains("Automation Exercise");
    }
    public void clickTestCases() {
        testCasesButton.click();
    }
    public void addProductsToCart() {
        try {
            // Wait until at least one product is visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='product-image-wrapper']")));

            // Get all products
            List<WebElement> products = driver.findElements(By.xpath("//div[@class='product-image-wrapper']"));

            if (products.isEmpty()) {
                System.out.println("No products found on the page!");
                return;
            }

            WebElement firstProduct = products.get(0);

            // Hover and click 'Add to cart' using Actions
            Actions actions = new Actions(driver);
            actions.moveToElement(firstProduct).perform();

            WebElement addToCartBtn = firstProduct.findElement(By.xpath(".//a[contains(text(),'Add to cart')]"));
            wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
            addToCartBtn.click();

            System.out.println("Product added to cart successfully!");

        } catch (Exception e) {
            System.out.println("Error adding product to cart: " + e.getMessage());
        }
    }
    public void clickCart() {
        cartButton.click();
    }

}
