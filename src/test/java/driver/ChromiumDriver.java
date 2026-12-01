package driver;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import reader.ConfigReader;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static pages.BasePage.chromeDriver;

public class ChromiumDriver extends DriverLauncher{

    @Override
    public void setup() {
        Map<String, Object> prefs = new HashMap<>();

        prefs.put("autofill.profile_enabled", false);
        prefs.put("autofill.credit_card_enabled", false);
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        ChromeOptions options = new ChromeOptions();

        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);

        // Reklam engelleme
        ChromeDriver chromeDriver = (ChromeDriver) driver;
        chromeDriver.executeCdpCommand(
                "Network.enable", new HashMap<>()
        );
        chromeDriver.executeCdpCommand(
                "Network.setBlockedURLs", Map.of(
                        "urls", List.of(
                                "*googlesyndication.com*",
                                "*doubleclick.net*",
                                "*googleadservices.com*",
                                "*adservice.google.com*"
                        )
                )
        );
    }

    @Override
    public void loadProps(){
        ConfigReader.load();
        url = ConfigReader.props.getProperty("url");
        driver.navigate().to(url);
    }
}
