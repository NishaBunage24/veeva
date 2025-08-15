
package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class HomePage {
    WebDriver driver;
    WebDriverWait wait;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToJackets() throws InterruptedException {
        try {
            PageUtils pageUtils = new PageUtils(driver);
            pageUtils.closePresaleTicketDialog();
            WebElement shopMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("SHOP")));
            shopMenu.click();
            System.out.println("Shop menu clicked");
            System.out.println("Before : " + driver.getWindowHandle());
            Set<String> allWindows = driver.getWindowHandles();
            allWindows.forEach(window -> {
                if (!window.equals(driver.getWindowHandle())) {
                    driver.switchTo().window(window);
                    System.out.println("Switched to new window: " + window);
                }
            });
            Thread.sleep(4000); // Wait for the menu to expand

            Actions actions = new Actions(driver);
            System.out.println("After : " + driver.getWindowHandle());

            WebElement menMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[@aria-label='Men']")));
            actions.moveToElement(menMenu).perform();
            System.out.println("Mens Selected");
            // Thread.sleep(4000); // Wait for the menu to expand

            WebElement jacketsLink = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//li[@role='menuitem']//div[@class='dropdown-link-text' and text()='Jackets']/parent::a")));
            jacketsLink.click();
            System.out.println("Jackets link clicked");

            Thread.sleep(4000); // Wait for the menu to expand
        } catch (NoSuchElementException e) {
            System.out.println("Element not found: " + e.getMessage() + e.getCause());
        } catch (TimeoutException e) {
            System.out.println("Element not found within the timeout period: " + e.getMessage());
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
    }
}