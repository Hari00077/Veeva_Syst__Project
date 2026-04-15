package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;

public class HomePage {

    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    By searchBox = By.id("twotabsearchtextbox");
    By searchButton = By.id("nav-search-submit-button");

    public void search(String product) {

        WebElement box = wait.until(
                ExpectedConditions.visibilityOfElementLocated(searchBox)
        );

        box.clear();
        box.sendKeys(product);

        wait.until(
                ExpectedConditions.elementToBeClickable(searchButton)
        ).click();
    }
}