package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.MenJacketsPage;
import pages.PageUtils;
import pages.WarriorsShop;
import utils.FileUtil;
import utils.ConfigReader;

import java.util.List;

public class JacketScraperTest extends BaseTest {

    @Test
    public void scrapeJacketsTest() {
        test = extent.createTest("Test Case 1:Scrape Jackets Test");

        try {
            HomePage homePage = new HomePage(driver);
            PageUtils pageUtils = new PageUtils(driver);
            MenJacketsPage jacketsPage = new MenJacketsPage(driver);
            WarriorsShop warriorsShop = new WarriorsShop(driver);

            pageUtils.closePresaleTicketDialog();
            test.info("Closed presale ticket dialog if it was present");

            homePage.clickOnMenu("SHOP");
            test.info("Clicked on SHOP menu");

            warriorsShop.navigateToWarriorsShop();
            test.info("Navigated to Warriors Shop page");
            Assert.assertEquals(ConfigReader.get("jacketsPageTitle"), driver.getTitle(),
                    "Page title does not match");

            List<String> jacketData = jacketsPage.scrapeAllJackets();
            Assert.assertFalse(jacketData.isEmpty(), "No jacket data found");
            test.info("Scraped jacket data from all pages");

            FileUtil.writeToFile(jacketData, ConfigReader.get("output.file"));
            test.pass("Jacket data saved to " + ConfigReader.get("output.file"));
            test.info("To view file in new tab: <a href='../jackets_data.txt' target='_blank'>Click here</a>");

        } catch (Exception e) {
            test.fail("Test failed due to: " + e.getMessage());
        }
    }
}
