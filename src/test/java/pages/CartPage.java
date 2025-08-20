package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.List;

public class CartPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(id = "cart_info")
    private WebElement cartTable;

    @FindBy(css = ".cart_quantity_delete")
    private List<WebElement> removeProductButtons;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void verifyCartHasProducts(int expectedCount) {
        wait.until(ExpectedConditions.visibilityOf(cartTable));
        List<WebElement> cartRows = getCartRows();
        Assert.assertEquals(cartRows.size(), expectedCount, "Cart product count mismatch");

        for (WebElement row : cartRows) {
            List<WebElement> cols = row.findElements(By.tagName("td"));
            double price = Double.parseDouble(cols.get(2).getText().replaceAll("[^0-9.]", ""));
            int qty = Integer.parseInt(cols.get(3).getText());

            Assert.assertTrue(price > 0, "Price should be greater than 0");
            Assert.assertTrue(qty > 0, "Quantity should be greater than 0");
        }
    }

    public void removeFirstProduct() {
        if (!removeProductButtons.isEmpty()) {
            WebElement firstButton = removeProductButtons.get(0);
            firstButton.click();

            waitForCartUpdate(firstButton);

            // Refresh the list after removal to avoid stale element
            removeProductButtons = driver.findElements(By.cssSelector(".cart_quantity_delete"));
        } else {
            Assert.fail("No product to remove");
        }
    }

    public void waitForCartUpdate(WebElement removedElement) {
        // Wait for the clicked element to become stale
        wait.until(ExpectedConditions.stalenessOf(removedElement));

        // Wait until cart table is visible again
        wait.until(ExpectedConditions.visibilityOf(cartTable));

        // Optional: wait until any loading indicators disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".loading, .ajax-loading")));
    }

    /** Returns all product rows in the cart */
    public List<WebElement> getCartRows() {
        wait.until(ExpectedConditions.visibilityOf(cartTable));
        return cartTable.findElements(By.xpath(".//tbody/tr"));
    }

    /** Returns the current number of products in the cart */
    public int getCartProductCount() {
        return getCartRows().size();
    }

    /** Checks if the cart page/table is visible */
    public boolean isCartPageVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(cartTable));
            return cartTable.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
