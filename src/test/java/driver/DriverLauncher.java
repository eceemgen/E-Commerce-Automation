package driver;

import org.openqa.selenium.WebDriver;
import reader.ConfigReader;

public abstract class DriverLauncher {

    static WebDriver driver;
    static String url="";
    public abstract void loadProps();
    public abstract void setup();

    public static String getUrl() {
        return url;
    }
    public static WebDriver getDriver() {
        return driver;
    }

}
