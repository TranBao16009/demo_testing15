package driver;

import org.openqa.selenium.WebDriver;

public class DriverFactory {
    private  static ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    //Phhuowng thức để thiết lập WebDtiver cho Thread hiện tại
    public static void setDriverThreadLocal (WebDriver driver){
        driverThreadLocal.set(driver);
    }

    //Phương thức để lấy WưbDriver của Thread hiện tại
    public static WebDriver getDriver(){
        return driverThreadLocal.get();
    }

    //Phương thức để xoá Webdriver của Thread hiện tại
    public static void removeDriver(){
        driverThreadLocal.remove();
    }
}
