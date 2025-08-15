package pages;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class NewsAndFeaturesPage {
    WebDriver driver;
    WebDriverWait wait;
    Actions actions;

    public NewsAndFeaturesPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
    }

    // Hover and click "New & Features" if needed
    public void clickNewAndFeatures() {
        try {
            PageUtils pageUtils = new PageUtils(driver);
            pageUtils.closePresaleTicketDialog();
            WebElement menuItem = driver.findElement(By
                    .xpath("//nav[@aria-label='header-secondary-menu']//ul[@role='menubar']//span[text()='...']"));
            actions.moveToElement(menuItem).perform();
            Thread.sleep(6000); // Wait for the sub-menu to appear

            actions.moveToElement(driver.findElement(By
                            .linkText("News & Features")))
                    .click().perform();
            // selectSubMenuItem("News & Features");
            Thread.sleep(6000); // Wait for the sub-menu to appear

        } catch (NoSuchElementException e) {
            System.out.println("New & Features menu item not found: " + e.getMessage() + e.getCause());
        } catch (ElementClickInterceptedException e) {
            System.out.println("Failed to click New & Features: " + e.getMessage());
        } catch (StaleElementReferenceException e) {
            System.out.println("Stale element reference: " + e.getMessage());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    // Get all video feeds from the "New & Features" page
    public List<WebElement> getAllVideoFeeds() {
        return driver.findElements(By.xpath("//div[@data-testid='tile-article']//descendant::time//span"));
    }

    // Count feeds with 3 days or more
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

    // Select a sub-menu item from the subMenu
    public void selectSubMenuItem(String subMenuItem) {
        try {
            WebElement subMenu1 = wait.until(ExpectedConditions.elementToBeClickable(By
                    .linkText(subMenuItem)));
            subMenu1.click();

            WebElement subMenu = wait.until(ExpectedConditions.visibilityOfElementLocated(By
                    .xpath("//nav[@aria-label='header-secondary-menu']//a[contains(@class,'DropdownChild')]")));
            List<WebElement> items = subMenu.findElements(By
                    .xpath("//nav[@aria-label='header-secondary-menu']//a[contains(@class,'DropdownChild')]"));
            for (WebElement item : items) {
                if (item.getText().equalsIgnoreCase(subMenuItem)) {
                    item.click();
                    return;
                }
            }
            System.out.println("Clicked on :" + subMenuItem);
        } catch (NoSuchElementException e) {
            System.out.println("Sub-menu not found: " + e.getMessage());
        }
    }

}
