
package pages;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Clicks on the specified menu item in the shop.
     *
     * @param menuName The name of the menu item to click.
     */
    public void clickOnMenu(String menuName) {
        try {
            WebElement shopMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(menuName)));
            shopMenu.click();
            BaseTest.logger.info("Shop menu clicked: {}", menuName);
        } catch (NoSuchElementException e) {
            BaseTest.logger.info("Element not found: {}", e.getMessage(), e.getCause());
        } catch (TimeoutException e) {
            BaseTest.logger.info("Element not found within the timeout period: {}", e.getMessage());
        } catch (Exception e) {
            BaseTest.logger.info("An unexpected error occurred: {}", e.getMessage());
        }
    }
}