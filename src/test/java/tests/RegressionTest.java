package tests;

import org.junit.Assert;
import org.junit.Test;
import pages.BasePage;
import pages.MainPage;

import static pages.BasePage.chromeDriver;

public class RegressionTest extends BaseTest {

    @Test
    public void e2eTest(){
        String navigatedUrl = chromeDriver.getUrl();
        Assert.assertEquals("https://automationexercise.com/",navigatedUrl);
        MainPage mainPage = new MainPage();
        mainPage.registerUser();
        String actualUrl = BasePage.getDriver().getCurrentUrl();
        Assert.assertEquals("https://automationexercise.com/signup",actualUrl);
        mainPage.createAccount();
    }
}
