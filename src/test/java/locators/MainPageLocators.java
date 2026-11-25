package locators;

import driver.ChromiumDriver;
import driver.DriverLauncher;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import tests.BaseTest;

import java.time.Duration;

public class MainPageLocators {


    private By signUpLocator = By.xpath("//a[@href=\"/login\"]");
    private By nameLocator = By.xpath("//input[@data-qa=\"signup-name\"]");
    private By emailLocator = By.xpath("//input[@data-qa=\"signup-email\"]");
    private By signupButtonLocator = By.xpath("//button[@type=\"submit\" and text()='Signup']");
    private By genderButtonLocator = By.xpath("//input[@id=\"id_gender2\"]");



    private By passwordLocator = By.xpath("//input[@type=\"password\"]");
    private WebElement passwordLocatorElement;
    private WebElement genderButtonLocatorElement;
    private WebElement signupButtonLocatorElement;
    private WebElement emailLocatorElement;
    private WebElement nameLocatorElement;
    private WebElement signUpLocatorElement;


    public By getPasswordLocator() {
        return passwordLocator;
    }

    public WebElement getPasswordLocatorElement() {
        passwordLocatorElement = BasePage.getDriver().findElement(getPasswordLocator());
        return passwordLocatorElement;
    }

    public WebElement getGenderButtonLocatorElement() {
        genderButtonLocatorElement = BasePage.getDriver().findElement(getGenderButtonLocator());
        return genderButtonLocatorElement;
    }

    public By getGenderButtonLocator() {
        return genderButtonLocator;
    }
    public By getEmailLocator() {
        return emailLocator;
    }

    public By getNameLocator() {
        return nameLocator;
    }

    public By getSignupButtonLocator() {
        return signupButtonLocator;
    }

    public WebElement getSignupButtonLocatorElement() {
        signupButtonLocatorElement = BasePage.getDriver().findElement(getSignupButtonLocator());
        return signupButtonLocatorElement;
    }

    public WebElement getEmailLocatorElement() {
        emailLocatorElement = BasePage.getDriver().findElement(getEmailLocator());
        return emailLocatorElement;
    }

    public WebElement getNameLocatorElement() {
        nameLocatorElement = BasePage.getDriver().findElement(getNameLocator());
        return nameLocatorElement;
    }

    public By getSignUpLocator() {
        return signUpLocator;
    }

    public WebElement getSignUpLocatorElement() {
        signUpLocatorElement = BasePage.getDriver().findElement(getSignUpLocator());
        return signUpLocatorElement;
    }

    public void sendNameValue(){
        getNameLocatorElement().click();
        getNameLocatorElement().sendKeys(DriverLauncher.getName());
    }

    public void sendEmailValue(){
        getEmailLocatorElement().click();
        getEmailLocatorElement().sendKeys(DriverLauncher.getEmail());
    }

    public void sendPasswordValue(){
        getPasswordLocatorElement().click();
        getPasswordLocatorElement().sendKeys(DriverLauncher.getPassword());
    }
}
