package base;

import java.lang.reflect.Method;

import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.microsoft.playwright.*;

import utils.ExtentManager;
import utils.ScreenshotUtil;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected Page page;

    protected ExtentReports extent;
    protected ExtentTest test;

    @BeforeMethod
    public void setUp(Method method) {

        // Reporting
        extent = ExtentManager.getInstance();
        test = extent.createTest(method.getName());

        // Playwright setup
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions()
                        .setHeadless(false)
                        .setSlowMo(1000)
        );
        page = browser.newPage();
    }

    @AfterMethod
    public void tearDown(ITestResult result) {

        if (result.getStatus() == ITestResult.FAILURE) {
            test.fail(result.getThrowable());
            
            // Capture Screenshot and Attach at Failure
            String screenshotPath = ScreenshotUtil.takeScreenshot(page, result.getName());
            System.out.println("Screenshot Path is **********"+screenshotPath);
            
    		String projectpath = System.getProperty("user.dir");
    		String absolutepath = projectpath+"/"+screenshotPath;
            System.out.println("Screenshot Path is **********"+absolutepath);

            test.addScreenCaptureFromPath(absolutepath, "Screenshot");
            
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            test.pass("Test Passed");
        } else {
            test.skip("Test Skipped");
        }

        extent.flush();

        if (browser != null) browser.close();
        if (playwright != null) playwright.close();
    }
}
