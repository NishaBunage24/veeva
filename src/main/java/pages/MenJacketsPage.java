
package pages;

import base.BaseTest;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class MenJacketsPage extends BaseTest {
    WebDriver driver;
    WebDriverWait wait;

    public MenJacketsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public List<String> scrapeAllJackets() {
        jacketDetails.add("price" + " | " + "title");

        while (true) {
            wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//div[@class='product-card row']")));
            List<WebElement> jackets = driver.findElements(By.xpath("//div[@class='product-card row']"));
            System.out.println("Number of jackets found on this page: " + jackets.size());
            try {
                for (WebElement jacket : jackets) {
                    String price = jacket.findElement(By.cssSelector("span.money-value")).getText();
                    String title = jacket.findElement(By.cssSelector("div.product-card-title")).getText();
                    System.out.println("Title: " + title + ", Price: " + price);
                    jacketDetails.add(price + " | " + title);
                }
            } catch (NoSuchElementException e) {
                System.out.println("Element not found: " + e.getMessage());
            } catch (StaleElementReferenceException e) {
                System.out.println("Stale element reference: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("An error occurred while scraping jackets: " + e.getMessage());
            }

            ( (TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            try {
                WebElement nextBtn = driver.findElement(By.cssSelector("li.next-page"));
                if (nextBtn.getAttribute("class").contains("disabled")) break;
                nextBtn.click();
                Thread.sleep(3000);
            } catch (Exception e) {
                System.out.println("An error occurred while clicking on next button: " + e.getMessage());
                break;
            }
        }

        return jacketDetails;
    }
}
