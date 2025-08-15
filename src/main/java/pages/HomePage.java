
package pages;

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

    public void clickOnMenu(String menuName) {
        try {
            WebElement shopMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText(menuName)));
            shopMenu.click();
            System.out.println("Shop menu clicked");
            System.out.println("Before Title: " + driver.getTitle());
        } catch (NoSuchElementException e) {
            System.out.println("Element not found: " + e.getMessage() + e.getCause());
        } catch (TimeoutException e) {
            System.out.println("Element not found within the timeout period: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}