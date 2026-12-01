package pages;

import locators.MainPageLocators;
import org.jspecify.annotations.Nullable;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.latest.runtime.model.ExceptionThrown;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

public class MainPage {

 MainPageLocators mainPageLocator = new MainPageLocators();

 public void registerUser() {
  mainPageLocator.getSignUpLocatorElement().click();
  mainPageLocator.sendNameValue();
  mainPageLocator.sendEmailValue();
  WebDriverWait wait = new WebDriverWait(
          BasePage.getDriver(), Duration.ofSeconds(10)
  );
  mainPageLocator.getSignupButtonLocatorElement().click();
 }

 public void createAccount() {
  mainPageLocator.getGenderButtonLocatorElement().click();
  mainPageLocator.sendPasswordValue();
  mainPageLocator.selectDate();
  mainPageLocator.setNameSurname();
  mainPageLocator.setContactInfo();
  JavascriptExecutor js = (JavascriptExecutor)BasePage.getDriver();
  js.executeScript("window.scrollBy(0, 50)");
  mainPageLocator.getCreateAccountLocatorElement().click();
 }

 public boolean verifyAccountCreation() {
  return mainPageLocator.verifyTitle();
 }

 public void clickContButton() {
  mainPageLocator.clickContinue();
 }

 public void signOutAccount() {
  mainPageLocator.signOut();
 }

 public void signInAccount() {
  mainPageLocator.signIn();
 }

 public void searchProducts(){
  mainPageLocator.searchProduct();
 }

 public boolean verifyProducts() {
  mainPageLocator.getNumberOfProducts();
  return mainPageLocator.verifyProductNames();
 }

 public void getProductDetails(){
  JavascriptExecutor js = (JavascriptExecutor)BasePage.getDriver();
  js.executeScript("window.scrollBy(0, 200)");
  mainPageLocator.getNameValue();
  mainPageLocator.getPriceValue();
  mainPageLocator.clickOnViewProduct();
 }

 public boolean verifyRequestedProducts(){
 return mainPageLocator.verifySelectedProduct();
 }

 public void addProductToCart(){
  mainPageLocator.addToCart();
 }

 public boolean verifyAddingProcess(){
  mainPageLocator.clickPopup();
  return true;
 }

 public boolean verifyCartDetails(){
  return mainPageLocator.verifyCart();
 }

 public void clickCheckoutButton(){
  mainPageLocator.clickCheckout();
 }

}
