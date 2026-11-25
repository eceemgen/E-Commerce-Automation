package tests;

import driver.ChromiumDriver;
import driver.DriverLauncher;
import org.junit.BeforeClass;

import static pages.BasePage.chromeDriver;


public class BaseTest {

    @BeforeClass
    public static void startBrowser(){
        chromeDriver.setup();
        chromeDriver.loadProps();
    }
}
