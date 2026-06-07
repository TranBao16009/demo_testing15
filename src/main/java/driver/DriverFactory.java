package driver;

import io.appium.java_client.AppiumDriver;


public class DriverFactory {
    private  static ThreadLocal<AppiumDriver> driverThreadLocal = new ThreadLocal<>();

    //Phuong thức để thiết lập AppiumDriver cho Thread hiện tại
    public static void setDriverThreadLocal (AppiumDriver driver){
        driverThreadLocal.set(driver);
    }

    //Phương thức để lấy AppiumDriver của Thread hiện tại
    public static AppiumDriver getDriver(){
        return driverThreadLocal.get();
    }

    //Phương thức để xoá AppiumDriver của Thread hiện tại
    public static void removeDriver(){
        driverThreadLocal.remove();
    }
}
