package testcases.register;

import Base.BaseTest;
import Report.ExtentReportManager;
import driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CommonDialog;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.UUID;

public class Register01_Verify_Valid_Register extends BaseTest {


    @Test
    public void test_valid_register() {
          // tat automation bar
        WebDriver driver = DriverFactory.getDriver();
        driver.manage().window().maximize();
        ExtentReportManager.info("Buoc 1: mo trinh duyet va truy cap trong Demo1");
        LOG.info("Buoc 1: Mo trinh duyet va truy cap vao trang Demo1");
        driver.get("https://demo1.cybersoft.edu.vn");

        //khai bao WebDriverWait
//        WebDriverWait wait = new WebDriverWait(chromeDriver, Duration.ofSeconds(30));

        //khai bao FluentWait
        FluentWait<WebDriver> wait = new FluentWait<>(driver);
        wait.withTimeout(Duration.ofSeconds(30)); // set time out chờ
        wait.pollingEvery(Duration.ofSeconds(1)); // sau bao lâu kiểm tra lại
        wait.ignoring(NoSuchElementException.class); // khai báo exception bỏ qua

        //Khai bao page object
        HomePage homePage = new HomePage(driver);
        RegisterPage registerPage = new RegisterPage(driver);
        LoginPage loginPage = new LoginPage(driver);

        //Pre-condition: User is on Register page
        //Click on 'Đăng Ký' link on the top right
        ExtentReportManager.info("Buoc 2: Click vao link 'Dang ky' tren thanh dieu huong");
        LOG.info("Buoc 2: Click vao link 'Dang ky' tren thanh dieu huong");
        homePage.getTopBarNavigation().navigateToRegisterPage();

        ExtentReportManager.info("Buoc 3: Nhap thong tin hop le vao form dang ky");
        LOG.info("Buoc 3: Nhap thong tin hop le vao form dang ky");
        //Step 1: Enter account on 'Tài Khoản' textbox
        String accountName = UUID.randomUUID().toString(); // 32 ky tu
        String email = accountName + "@example.com";
        System.out.println("Account: " + accountName);
        System.out.println("Email: " + email);

        ExtentReportManager.info("Buoc 4: Nhap thong tin hop le vao o tai khoan");
        LOG.info("Buoc 4: Nhap thong tin hop le vao o tai khoan");
        //khai bao locator kieu By (chưa tìm element)
        registerPage.enterAccount(accountName);

        ExtentReportManager.info("Buoc 5: Nhap thong tin hop le vao o mat khau ");
        LOG.info("Buoc 5: Nhap thong tin hop le vao o mat khau ");
        //Step 2: Enter password
        String password = "123456";
        registerPage.enterPassword(password);

        ExtentReportManager.info("Buoc 6: Nhap thong tin hop le vao o nhap lai mat khau");
        LOG.info("Buoc 6: Nhap thong tin hop le vao o nhap lai mat khau");
        //Step 3: Re-enter password
        registerPage.reEnterPassword(password);

        ExtentReportManager.info("Buoc 7: Nhap thong tin hop le vao o Ho ten");
        LOG.info("Buoc 7: Nhap thong tin hop le vao o Ho ten");
        //Step 4: Enter fullname
        registerPage.enterFullName("John Johnson");

        ExtentReportManager.info("Buoc 8: Nhap thong tin hop le vao o email");
        LOG.info("Buoc 8: Nhap thong tin hop le vao o email");
        //Step 5: Enter email
        registerPage.enterEmail(email);

        ExtentReportManager.info("Buoc 9: click vao button'Dang ky'");
        LOG.info("Buoc 9: click vao button'Dang ky'");
        //Step 6: Click register
        registerPage.clickRegister();

        //Step 7: Verify valid register successfully
        //VP1 (Verify Point 1): 'Đăng Ký thành công' message displays
        ExtentReportManager.info("Buoc 10: Kiem tra message 'Dang ky thanh cong' hien thi");
        LOG.info("Buoc 10: Kiem tra message 'Dang ky thanh cong' hien thi");
        CommonDialog commonDialog = new CommonDialog(driver);
        String recordedRegisterMsg = commonDialog.getMsg();
        Assert.assertEquals(recordedRegisterMsg, "Đăng ký thành công", "Register text message failed !");

        //Wait message dialog disappear
        ExtentReportManager.info("Buoc 11: click vao button 'Dong' tren message dialog");
        LOG.info("Buoc 11: click vao button 'Dong' tren message dialog");
        commonDialog.waitforDialogDisappear();
//        wait.until(ExpectedConditions.invisibilityOfElementLocated(byLblRegisterMsg));
//        commonDialog.clickBtnAgree();

        //VP2: Login successfully with registered account
        ExtentReportManager.info("Buoc 12: click vao link 'Dang nhap' tren thanh dieu huong");
        LOG.info("Buoc 12: click vao link 'Dang nhap' tren thanh dieu huong");
        //Click 'Dang Nhap' link
        registerPage.getTopBarNavigation().navigateToLoginPage();

        ExtentReportManager.info("Buoc 13: nhap thong tin hop le vao o tai khoan");
        LOG.info("Buoc 13: nhap thong tin hop le vao o tai khoan");
        //Enter account to login
        loginPage.enterAccount(accountName);

        ExtentReportManager.info("Buoc 14: nhap thong tin vao o mat khau");
        LOG.info("Buoc 14: nhap thong tin vao o mat khau");
        //Enter password to login
        loginPage.enterPassword(password);

        ExtentReportManager.info("Buoc 15: click vao button'Dang nhao'");
        LOG.info("Buoc 15: click vao button'Dang nhao'");
        //Click 'Dang Nhap' button
        loginPage.clickLogin();

        ExtentReportManager.info("Buoc 16: Kiem tra message 'Dang nhap thanh cong' hien thi");
        LOG.info("Buoc 16: Kiem tra message 'Dang nhap thanh cong' hien thi");
        //VP: 'Đăng nhập thành công' message displays
        String recordedLoginMsg = commonDialog.getMsg();
        Assert.assertEquals(recordedLoginMsg, "Đăng nhập thành công", "Login text message failed !");

//        driver.quit(); // Close browser & Quit chromedriver process
    }
}
