package Base;

import Constants.TimeOutConstants;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class BasePage {
    //thuoc tinh
    protected WebDriver driver;
    protected final Logger LOG = LogManager.getLogger(getClass());
    public BasePage(WebDriver webDriver){
        this.driver = webDriver;
    }


    //phuong thuc
    public WebElement waitforElementVisible(By locator, long timeOutInSec){
        LOG.info("Waiting for element visible with lcator" + locator.toString() + "and timeout" + timeOutInSec + "second");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        return element;
    }
    public WebElement waitforElementClickable(By locator, long timeOutInSec){
        LOG.info("Waiting for element clickable with lcator" + locator.toString() + "and timeout" + timeOutInSec + "second");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
        return element;
    }

    public  void inputText(By locator, String text, long timeOutInSec){
        LOG.info("Inputting text: '" + text + "' into element with locator:" + locator.toString() + "and timeout: " + timeOutInSec + "second");
        //code nhan text vao o input
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
//        WebElement txt = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        WebElement element = waitforElementVisible(locator,timeOutInSec);
        element.sendKeys(text);
    }
    public  void inputText(By locator, String text){
       inputText(locator, text, TimeOutConstants.TIME_OUT_DEFAULT);
    }

   public void click(By locator, long timeOutInSec){
//       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOutInSec));
//       WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(locator));
       LOG.info("Clicking on element with locator:" + locator.toString() +"and timeout" + timeOutInSec +"second");
       WebElement btn = waitforElementClickable(locator, timeOutInSec);

       btn.click();
   }
    public void click(By locator){
     click(locator, TimeOutConstants.TIME_OUT_DEFAULT);
    }
    public String getText(By locator, long timeOutInSec){
        LOG.info("Getting text from element with locator:" + locator.toString() + "and timeout:" + timeOutInSec + "second");
        WebElement element = waitforElementVisible(locator,timeOutInSec);

        return element.getText();
    }
    public String getText(By locator){
        return getText(locator, TimeOutConstants.TIME_OUT_DEFAULT);
    }
}
