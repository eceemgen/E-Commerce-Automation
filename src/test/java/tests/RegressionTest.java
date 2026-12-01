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
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        String actualUrl = BasePage.getDriver().getCurrentUrl();
        Assert.assertEquals("https://automationexercise.com/signup",actualUrl);
        mainPage.createAccount();
        Assert.assertTrue(mainPage.verifyAccountCreation());
        mainPage.clickContButton();
        mainPage.signOutAccount();
        mainPage.signInAccount();


        mainPage.searchProducts();
        Assert.assertTrue(mainPage.verifyProducts());
        mainPage.getProductDetails();
        Assert.assertTrue(mainPage.verifyRequestedProducts());
        mainPage.addProductToCart();
        Assert.assertTrue(mainPage.verifyAddingProcess());
        Assert.assertTrue(mainPage.verifyCartDetails());
        mainPage.clickCheckoutButton();

    }
}
