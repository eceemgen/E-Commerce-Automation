package pages;

import locators.MainPageLocators;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    MainPageLocators mainPageLocator = new MainPageLocators();

     public void registerUser(){
      mainPageLocator.getSignUpLocatorElement().click();
      mainPageLocator.sendNameValue();
      mainPageLocator.sendEmailValue();
      WebDriverWait wait = new WebDriverWait(
             BasePage.getDriver() , Duration.ofSeconds(10)
      );
      mainPageLocator.getSignupButtonLocatorElement().click();
     }

     public void createAccount(){
      mainPageLocator.getGenderButtonLocatorElement().click();
      mainPageLocator.sendPasswordValue();

     }

}
