package driver;

import org.openqa.selenium.WebDriver;
import reader.ConfigReader;

public abstract class DriverLauncher {

    static WebDriver driver;
    static String url="";
    static String name="";
    static String email="";
    static String password="";
    public abstract void loadProps();
    public abstract void setup();

    public static String getPassword() {
        return password;
    }
    public static String getName() {
        return name;
    }

    public static String getEmail() {
        return email;
    }

    public static String getUrl() {
        return url;
    }
    public static WebDriver getDriver() {
        return driver;
    }


}
