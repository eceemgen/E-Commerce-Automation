package tests;

import org.junit.Assert;
import org.junit.Test;

import static pages.BasePage.chromeDriver;

public class NavigateTest extends BaseTest{

    @Test
    public void navigateUrl(){
        String navigatedUrl = chromeDriver.getUrl();
        Assert.assertEquals("https://automationexercise.com/",navigatedUrl);
    }
}
