
package base;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import utils.ConfigReader;
import utils.ExtentManager;

import java.util.ArrayList;
import java.util.List;

public class BaseTest extends ExtentManager {
    protected WebDriver driver;
    protected static ExtentReports extent;
    protected static ExtentTest test;
    public List<String> jacketDetails = new ArrayList<>();
    public static final Logger logger = LoggerFactory.getLogger(BaseTest.class);

    @BeforeSuite
    public void setupReport() {
        extent = ExtentManager.getInstance();
        System.out.println("ExtentReports initialized.");
    }


    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get(ConfigReader.get("base.url"));
        logger.info("Navigated to: {}", ConfigReader.get("base.url"));
    }

    @AfterSuite
    public void tearDownReport() {
        extent.flush();
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

}
