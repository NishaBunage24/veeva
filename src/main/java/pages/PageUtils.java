package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageUtils {
    WebDriver driver;
    WebDriverWait wait;

    public PageUtils(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void closePresaleTicketDialog() {
        try {
            WebElement dialog = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='x']")));
            dialog.click();
            System.out.println("Dialog closed");
        } catch (NoSuchElementException e) {
            System.out.println("Presale ticket dialog not found: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("An error occurred while closing the presale ticket dialog: " + e.getMessage());
        }
    }
}
