package driver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import reader.ConfigReader;

public class ChromiumDriver extends DriverLauncher{

    @Override
    public void setup(){
        ChromeOptions chromeOptions = new ChromeOptions();
        chromeOptions.addArguments("--disable-notifications");
        chromeOptions.addArguments("--start-maximized");
        driver = new ChromeDriver(chromeOptions);
    }

    @Override
    public void loadProps(){
        ConfigReader.load();
        url = ConfigReader.props.getProperty("url");
        name = ConfigReader.props.getProperty("name");
        email = ConfigReader.props.getProperty("email");
        password = ConfigReader.props.getProperty("password");
        driver.navigate().to(url);
    }
}
