package Base;

import Report.ExtentReportManager;
import driver.AndroidDriverManager;
import driver.DriverFactory;
import driver.DriverManager;
import driver.DriverManagerFactory;
import io.appium.java_client.AppiumDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ConfigManager;

import java.lang.reflect.Method;

public class BaseTest {
    //khai bao logger de su dung trong cac class ke thua BaseTest

    protected final Logger LOG = LogManager.getLogger(getClass());


    @BeforeSuite
    public void BeforeSuite(){
        ExtentReportManager.initializeExtentReports();
    }

    @BeforeClass
    public void BeforeClass(){
        LOG.info("Starting before class - initialize driver");
        String platform = ConfigManager.getProperty("platform");
        DriverManager driverManager = DriverManagerFactory.getDriverManager(platform);

       // DriverManager driverManager = new AndroidDriverManager();
        driverManager.createDriver();

        AppiumDriver driver = driverManager.getDriver();
        DriverFactory.setDriverThreadLocal(driver);
    }

    @BeforeMethod
    //luu y: phai khoi tao report trong suit truoc khi goi createTest nay
    public void BeforMethod(Method method){
        //khoi tao test case cho extent report
        LOG.info("Starting before method - create test in extent report" + method.getName());
        //getName() : trả về tên của method đang được gọi
        ExtentReportManager.createTest(method.getName());

    }
    @AfterMethod
    public void AfterMethod(ITestResult testResult){
        LOG.info("Starting after method - check test result and capture screenshot if failed"+ testResult.getMethod().getMethodName());
        //Kiểm tra testcase cso status là fail thì mới thực hiện capture screenshot và ghi lỗi
        if (testResult.getStatus() == ITestResult.FAILURE){
            //capture screenshot khi testcase fail
            ExtentReportManager.captureScreenshot(DriverFactory.getDriver(), testResult.getMethod().getMethodName());
            //ghi lỗi vào extent report
            ExtentReportManager.fail(testResult.getThrowable().toString());
        }

    }

    @AfterClass
    public void AfterClass(){
        LOG.info("Starting after class - quit webdriver" );
        WebDriver driver = DriverFactory.getDriver();
        if (driver != null){
            driver.quit();
        }
        DriverFactory.removeDriver();
    }

    @AfterSuite
    public void AfterSuite(){
        LOG.info("Starting after suit - flush extent report");
        //ket thuc va ghi du lieu vao file report khi chay tat ca test case
        ExtentReportManager.flushReports();
        LOG.info("----Suit finished----");
    }
}
