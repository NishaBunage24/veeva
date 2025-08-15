package pages;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;

import java.time.Duration;
import java.util.List;
import java.util.Properties;

public class NewsAndFeaturesPage {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public NewsAndFeaturesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    /**
     * Clicks on the "News & Features" menu item from the ellipsis menu.
     * Waits for the page to load and verifies the URL.
     */
    public void clickNewAndFeatures() {
        try {

            //Over over ellipsis menu item
            WebElement menuItem = driver.findElement(By
                    .xpath("//li[@class='menu-item']//span[text()='...']"));
            actions.moveToElement(menuItem).perform();
            wait.until(ExpectedConditions.visibilityOfElementLocated(By
                    .linkText("News & Features")));

            // Click on "News & Features" sub-menu item
            actions.moveToElement(driver.findElement(By
                            .linkText("News & Features")))
                    .click().perform();
            Thread.sleep(6000); // Wait for the page to load
            wait.until(ExpectedConditions.urlContains(ConfigReader.get("newsPageUrl")));
            BaseTest.logger.info("Clicked on New & Features menu item");
        } catch (NoSuchElementException e) {
            BaseTest.logger.info("New & Features menu item not found: " + e.getMessage() + e.getCause());
        } catch (ElementClickInterceptedException e) {
            BaseTest.logger.info("Failed to click New & Features: {}", e.getMessage());
        } catch (StaleElementReferenceException e) {
            BaseTest.logger.info("Stale element reference: {}", e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Fetches all video feeds from the "New & Features" page.
     *
     * @return List of WebElements representing video feeds.
     */
    public List<WebElement> getAllVideoFeeds() {
        List<WebElement> allVedio;
        try {
            allVedio = driver.findElements(By.xpath("//div[@data-testid='tile-article']//descendant::time//span"));
            if (allVedio.isEmpty()) {
                throw new NoSuchElementException("Incorrect element identifier or No video feeds found on the page.");
            }
        } catch (NoSuchElementException e) {
            BaseTest.logger.info("No video feeds found: {}", e.getMessage());
            allVedio = List.of(); // Return an empty list if no elements found
        } catch (Exception e) {
            BaseTest.logger.info("An error occurred while fetching video feeds: " + e.getMessage());
            allVedio = List.of(); // Return an empty list in case of any other exception
        }
        return allVedio;
    }

    /**
     * Counts the number of feeds that have a time duration of 3 days or more.
     *
     * @param feeds List of WebElements representing the feeds.
     * @return The count of feeds with 3 days or more.
     */
    public int countFeedsWith3DOrMore(List<WebElement> feeds) {
        int count = 0;
        for (WebElement feed : feeds) {
            String text = feed.getText().toLowerCase();
            if (text.endsWith("d")) {
                int numberOdDays = Integer.parseInt(text.substring(0, text.length() - 1));
                if (numberOdDays >= 3) {
                    count++;
                } else {
                    System.out.println("Feed with less than 3d: " + text);
                }
            } else {
                System.out.println("Time mentioned is not in days " + text);
            }
        }
        return count;
    }
}
