package pages;

import base.BaseTest;
import org.openqa.selenium.*;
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

    /**
     * Closes the presale ticket dialog if it is present.
     * This method attempts to find the dialog and click the close button.
     */
    public void closePresaleTicketDialog() {
        try {
            WebElement dialog = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='x']")));
            dialog.click();
            BaseTest.logger.info("Presale ticket dialog closed successfully.");
        } catch (NoSuchElementException e) {
            BaseTest.logger.info("Presale ticket dialog not found: {}", e.getMessage());
        } catch (Exception e) {
            BaseTest.logger.info("An error occurred while closing the presale ticket dialog: {}", e.getMessage());
        }
    }
/**
     * Waits for the page to load completely.
     * This method uses JavaScript to check if the document's ready state is 'complete'.
     */
    public void waitForPageToLoad() {
        try {
            wait.until(webDriver -> ((String) ((JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState")).equals("complete"));
            BaseTest.logger.info("Page loaded successfully.");
        } catch (Exception e) {
            BaseTest.logger.error("Error waiting for page to load: {}", e.getMessage());
        }
    }

    /**
     * Sets the zoom level of the page.
     * This method uses JavaScript to set the zoom level to the specified percentage.
     *
     * @param zoomLevel The desired zoom level as a percentage (e.g., 100 for 100%).
     */
    public void setZoomLevel(int zoomLevel) {
        try {
            ((JavascriptExecutor) driver).executeScript("document.body.style.zoom = '" + zoomLevel + "%';");
            BaseTest.logger.info("Zoom level set to {}%.", zoomLevel);
        } catch (Exception e) {
            BaseTest.logger.error("Error setting zoom level: {}", e.getMessage());
        }
    }
}
