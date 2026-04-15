package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
import java.util.*;

public class CartPage {

    WebDriver driver;
    WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    By products = By.cssSelector("div.s-main-slot div[data-component-type='s-search-result']");
    By cartCount = By.id("nav-cart-count");

    public void selectFirstProduct() {

        List<WebElement> list = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(products)
        );

        if (list.size() == 0) {
            throw new RuntimeException("No products found");
        }

        WebElement first = list.get(0);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", first);

        String oldTab = driver.getWindowHandle();

        first.click();

        wait.until(driver -> driver.getWindowHandles().size() >= 1);

        Set<String> handles = driver.getWindowHandles();

        if (handles.size() > 1) {
            for (String handle : handles) {
                if (!handle.equals(oldTab)) {
                    driver.switchTo().window(handle);
                    break;
                }
            }
        }
    }

    public void clickAddToCart() {

        try {
            WebElement btn = wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.id("add-to-cart-button"))
            );
            btn.click();
            return;

        } catch (Exception e1) {

            try {
                WebElement altBtn = wait.until(
                        ExpectedConditions.presenceOfElementLocated(
                                By.xpath("//input[@value='Add to Cart']")
                        )
                );
                altBtn.click();
                return;

            } catch (Exception e2) {

                try {
                    WebElement buyNow = wait.until(
                            ExpectedConditions.presenceOfElementLocated(By.id("buy-now-button"))
                    );
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", buyNow);
                    return;

                } catch (Exception e3) {
                    throw new RuntimeException("No Add to Cart option available");
                }
            }
        }
    }

    public int getCartCount() {

        String count = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartCount)
        ).getText();

        return Integer.parseInt(count);
    }
}