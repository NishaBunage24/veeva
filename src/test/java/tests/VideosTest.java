package tests;

import base.BaseTest;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.NewsAndFeaturesPage;

import java.util.List;

public class VideosTest extends BaseTest {

    @Test
    public void testVideos() {
         test = extent.createTest("Scrape Jackets Test");

        try {
            NewsAndFeaturesPage newsPage = new NewsAndFeaturesPage(driver);
            newsPage.clickNewAndFeatures();
            test.info("Navigated to News and Features");
            System.out.println("Is extent Null? " + extent== null);


            List<WebElement> feeds = newsPage.getAllVideoFeeds();
            int totalFeeds = feeds.size();
            if (totalFeeds == 0) {
                test.fail("Failed to find any video feeds on the page.");
                Assert.fail();
                return;
            }
            int feeds3DOrMore = newsPage.countFeedsWith3DOrMore(feeds);

            test.info("Total video feeds: " + totalFeeds);
            test.info("Feeds with ≥ 3d: " + feeds3DOrMore);
            System.out.println("Is extent Null? " + extent== null);

        } catch (Exception e) {
            test.fail("Test failed due to: " + e.getMessage());
        } finally {
            test.info("Test completed");
        }
    }
}
