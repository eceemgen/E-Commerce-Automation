package pages;

import driver.ChromiumDriver;
import driver.DriverLauncher;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class BasePage {

    public static DriverLauncher chromeDriver = new ChromiumDriver();

    public static WebDriver getDriver(){
         return chromeDriver.getDriver();
    }
}
