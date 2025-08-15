package tests;

import base.BaseTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.NewsAndFeaturesPage;
import pages.PageUtils;
import utils.ConfigReader;

import java.util.List;

public class VideosTest extends BaseTest {

    @Test
    public void testVideos() {
        test = extent.createTest("Test Case 2:News and features Test");

        try {
            NewsAndFeaturesPage newsPage = new NewsAndFeaturesPage(driver);
            PageUtils pageUtils = new PageUtils(driver);

            pageUtils.closePresaleTicketDialog();
            test.info("Closed presale ticket dialog if present");

            //  pageUtils.setZoomLevel(80);
            //  pageUtils.waitForPageToLoad();
            newsPage.clickNewAndFeatures();
            logger.info("Title of the page: {}", driver.getTitle());
            Assert.assertEquals("News & Media | Golden State Warriors", driver.getTitle(), "Page title does not match");
            test.info("Navigated to News and Features");

            // pageUtils.setZoomLevel(100);
            List<WebElement> feeds = newsPage.getAllVideoFeeds();
            int totalFeeds = feeds.size();
            if (totalFeeds == 0) {
                test.fail("Failed to find any video feeds on the page.");
                return;
            }
            Assert.assertEquals(totalFeeds, Integer.parseInt(ConfigReader.get("TotalVideos")),
                    "No video feeds found on the page");
            test.pass("Total video feeds: " + totalFeeds);


            int feeds3DOrMore = newsPage.countFeedsWith3DOrMore(feeds);
            test.pass("Feeds with ≥ 3d: " + feeds3DOrMore);

        } catch (Exception e) {
            test.fail("Test failed due to: " + e.getMessage());
        } finally {
            test.info("Test completed");
        }
    }
}
