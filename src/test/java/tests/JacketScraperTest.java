package tests;

import base.BaseTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MenJacketsPage;
import utils.FileUtil;
import utils.ConfigReader;
import com.aventstack.extentreports.ExtentTest;

import java.util.List;

public class JacketScraperTest extends BaseTest {

    @Test
    public void scrapeJacketsTest() {
        test = extent.createTest("Scrape Jackets Test");

        try {
            System.out.println("Is extent Null? " + extent== null);
            HomePage homePage = new HomePage(driver);
            homePage.navigateToJackets();
            test.info("Navigated to Jackets section");
            System.out.println("Is extent Null? " + extent== null);
            MenJacketsPage jacketsPage = new MenJacketsPage(driver);
            List<String> jacketData = jacketsPage.scrapeAllJackets();
            test.info("Scraped jacket data from all pages");

            FileUtil.writeToFile(jacketData, ConfigReader.get("output.file"));
            test.pass("Jacket data saved to " + ConfigReader.get("output.file"));
            test.info("To view file in new tab: <a href='../jackets_data.txt' target='_blank'>Click here</a>");

        } catch (Exception e) {
            test.fail("Test failed due to: " + e.getMessage());
        }
    }
}
