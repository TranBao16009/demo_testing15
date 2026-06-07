package driver;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import utils.ConfigManager;

import javax.sound.sampled.Port;
import java.net.MalformedURLException;
import java.net.URL;

public class IOSDriverManager extends DriverManager {
    @Override
    public void createDriver() {
        XCUITestOptions iosOption = new XCUITestOptions();
        iosOption.setPlatformName("ios");
        iosOption.setAutomationName("XCUITest");
        iosOption.setDeviceName("iPhone 17 Pro Max");
        String XCUITest = "XCUITest";
        String udid = ConfigManager.getProperty("ios.udid");
        String deviceName = ConfigManager.getProperty("ios.deviceName");
        String app = ConfigManager.getProperty("ios.bundleid");
        String platformName = ConfigManager.getProperty("ios.platformName");
        String host = ConfigManager.getProperty("appium.host");
        String port = ConfigManager.getProperty("appium.port");


        iosOption.setPlatformName(platformName);
        iosOption.setAutomationName(XCUITest);
        iosOption.setDeviceName(deviceName);
        iosOption.setUdid(udid);
        iosOption.setApp(app);


        try{
            this.driver = new IOSDriver(new URL("http://" + host + ":" + port + "/"), iosOption);

        } catch (MalformedURLException e) {
            throw new RuntimeException();
        }
    }
}

