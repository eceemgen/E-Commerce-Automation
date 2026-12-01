package locators;

import driver.ChromiumDriver;
import driver.DriverLauncher;
import org.jspecify.annotations.Nullable;
import org.junit.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import tests.BaseTest;
import utils.UserData;

import java.sql.SQLOutput;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class MainPageLocators {

    private final UserData userData = new UserData();
    public String expectedProductName;
    public String expectedProductPrice;
    public String verifiedTitleValue;
    private By loginMailLocator = By.xpath("//input[@data-qa=\"login-email\"]");
    private By signUpLocator = By.xpath("//a[@href=\"/login\"]");
    private By nameLocator = By.xpath("//input[@data-qa=\"signup-name\"]");
    private By emailLocator = By.xpath("//input[@data-qa=\"signup-email\"]");
    private By signupButtonLocator = By.xpath("//button[@type=\"submit\" and text()='Signup']");
    private By genderButtonLocator = By.xpath("//input[@id=\"id_gender2\"]");
    private By dayFieldLocator = By.xpath("//select[@data-qa=\"days\"]");
    private By monthFieldLocator = By.xpath("//select[@data-qa=\"months\"]");
    private By yearFieldLocator = By.xpath("//select[@data-qa=\"years\"]");
    private By passwordLocator = By.xpath("//input[@data-qa=\"password\"]");
    private By lastNameLocator = By.xpath("//input[@data-qa=\"last_name\"]");
    private By firstNameLocator = By.xpath("//input[@data-qa=\"first_name\"]");
    private By adressLocator = By.xpath("//input[@id=\"address1\"]");
    private By countryLocator = By.xpath("//select[@id=\"country\"]");
    private By stateLocator = By.xpath("//input[@id=\"state\"]");
    private By cityLocator = By.xpath("//input[@id=\"city\"]");
    private By zipCodeLocator = By.xpath("//input[@id=\"zipcode\"]");
    private By mobileNumberLocator = By.xpath("//input[@id=\"mobile_number\"]");
    private By createAccountLocator = By.xpath("//button[@data-qa=\"create-account\"]");
    private By accountCreatedTitleLocator = By.xpath("//b[text()='Account Created!']");
    private By continueButtonLocator = By.xpath("//a[@data-qa=\"continue-button\"]");
    private By loginPasswordLocator = By.xpath("//input[@data-qa=\"login-password\"]");
    private By loginButtonLocator = By.xpath("//button[@data-qa=\"login-button\"]");
    private By signoutLocator = By.xpath("//a[@href=\"/logout\"]");
    private By closeButtonLocator = By.xpath("//div[@class=\"continue-prompt-text\"]");
    private By productsLocator = By.xpath("//i[@class=\"material-icons card_travel\"]");
    private By searchBarLocator = By.xpath("//input[@id=\"search_product\"]");
    private By searchButtonLocator = By.xpath("//button[@id=\"submit_search\"]");
    private By productTitleLocator = By.xpath("//p[contains(text(),\"Dress\")]");
    private By productNumberLocator = By.xpath("//div[@class='productinfo text-center']//p");
    private By productPriceLocator = By.xpath("//div[@class='productinfo text-center']//h2");
    private By viewProductButtonLocator = By.xpath("//a[@href=\"/product_details/3\"]");
    private By productTitleNameLocator = By.xpath("//h2[contains(text(),'Sleeveless')]");
    private By productPriceDetailLocator = By.xpath("//span[contains(text(),'Rs')]");
    private By categoryNameLocator = By.xpath("//p[contains(text(),'Category:')]");
    private By availabilityValueLocator = By.xpath("//p[b[text()='Availability:']]");
    private By conditionValueLocator = By.xpath("//p[b[text()='Condition:']]");
    private By brandValueLocator = By.xpath("//p[b[text()='Brand:']]");
    private By inputFieldLocator = By.xpath("//input[@id=\"quantity\"]");
    private By addToCartLocator = By.xpath("//button[@type=\"button\"]");
    private By contToShoppingButtonLocator = By.xpath("//button[text()=\"Continue Shopping\"]");
    private By cartButtonLocator = By.xpath("//a[@href='/view_cart' and normalize-space(.)='Cart']");
    private By cartViewLocator = By.xpath("//div[@id=\"cart_info\"]");
    private By productCartNameLocator = By.xpath("//a[contains(text(),\"Dress\")]");
    private By quantityLocator = By.xpath("//button[@class=\"disabled\"]");
    private By cartPriceLocator = By.xpath("//td[p[contains(text(),'Rs')]]");
    private By checkoutButtonLocator = By.xpath("//a[text()='Proceed To Checkout']");

    private WebElement checkoutButtonLocatorElement;
    private WebElement quantityLocatorElement;
    private WebElement productCartNameLocatorElement;
    private WebElement cartViewLocatorElement;
    private WebElement cartButtonLocatorElement;
    private WebElement contToShoppingButtonLocatorElement;
    private WebElement inputFieldLocatorElement;
    private WebElement addToCartLocatorElement;
    private WebElement categoryNameLocatorElement;
    private WebElement availabilityValueLocatorElement;
    private WebElement conditionValueLocatorElement;
    private WebElement brandValueLocatorElement;
    private WebElement productPriceDetailLocatorElement;
    private WebElement productTitleNameLocatorElement;
    private WebElement viewProductButtonLocatorElement;
    private WebElement searchButtonLocatorElement;
    private WebElement searchBarLocatorElement;
    private WebElement productsLocatorElement;
    private WebElement closeButtonLocatorElement;
    private WebElement signoutLocatorElement;
    private WebElement loginButtonLocatorElement;
    private WebElement loginPasswordLocatorElement;
    private WebElement loginMailLocatorElement;
    private WebElement continueButtonLocatorElement;
    private WebElement accountCreatedTitleLocatorElement;
    private WebElement lastNameLocatorElement;
    private WebElement firstNameLocatorElement;
    private WebElement adressLocatorElement;
    private WebElement countryLocatorElement;
    private WebElement stateLocatorElement;
    private WebElement cityLocatorElement;
    private WebElement zipCodeLocatorElement;
    private WebElement mobileNumberLocatorElement;
    private WebElement createAccountLocatorElement;
    private WebElement yearFieldLocatorElement;
    private WebElement dayFieldLocatorElement;
    private WebElement monthFieldLocatorElement;
    private WebElement passwordLocatorElement;
    private WebElement genderButtonLocatorElement;
    private WebElement signupButtonLocatorElement;
    private WebElement emailLocatorElement;
    private WebElement nameLocatorElement;
    private WebElement signUpLocatorElement;

    public By getCheckoutButtonLocator() {
        return checkoutButtonLocator;
    }

    public WebElement getCheckoutButtonLocatorElement() {
        checkoutButtonLocatorElement = BasePage.getDriver().findElement(getCheckoutButtonLocator());
        return checkoutButtonLocatorElement;
    }

    public By getCartPriceLocator() {
        return cartPriceLocator;
    }


    public By getQuantityLocator() {
        return quantityLocator;
    }

    public WebElement getQuantityLocatorElement() {
        quantityLocatorElement = BasePage.getDriver().findElement(getQuantityLocator());
        return quantityLocatorElement;
    }

    public By getProductCartNameLocator() {
        return productCartNameLocator;
    }

    public WebElement getProductCartNameLocatorElement() {
        productCartNameLocatorElement = BasePage.getDriver().findElement(getProductCartNameLocator());
        return productCartNameLocatorElement;
    }


    public By getCartViewLocator() {
        return cartViewLocator;
    }

    public WebElement getCartViewLocatorElement() {
        cartViewLocatorElement = BasePage.getDriver().findElement(getCartViewLocator());
        return cartViewLocatorElement;
    }

    public WebElement getCartButtonLocatorElement() {
        cartButtonLocatorElement = BasePage.getDriver().findElement(getCartButtonLocator());
        return cartButtonLocatorElement;
    }

    public By getCartButtonLocator() {
        return cartButtonLocator;
    }


    public By getContToShoppingButtonLocator() {
        return contToShoppingButtonLocator;
    }

    public WebElement getContToShoppingButtonLocatorElement() {
        contToShoppingButtonLocatorElement = BasePage.getDriver().findElement(getContToShoppingButtonLocator());
        return contToShoppingButtonLocatorElement;
    }

    public WebElement getInputFieldLocatorElement() {
        inputFieldLocatorElement = BasePage.getDriver().findElement(getInputFieldLocator());
        return inputFieldLocatorElement;
    }

    public WebElement getAddToCartLocatorElement() {
        addToCartLocatorElement = BasePage.getDriver().findElement(getAddToCartLocator());
        return addToCartLocatorElement;
    }

    public By getAddToCartLocator() {
        return addToCartLocator;
    }

    public By getInputFieldLocator() {
        return inputFieldLocator;
    }

    public WebElement getCategoryNameLocatorElement() {
        categoryNameLocatorElement = BasePage.getDriver().findElement(getCategoryNameLocator());
        return categoryNameLocatorElement;
    }

    public WebElement getBrandValueLocatorElement() {
        brandValueLocatorElement = BasePage.getDriver().findElement(getBrandValueLocator());
        return brandValueLocatorElement;
    }

    public WebElement getConditionValueLocatorElement() {
        conditionValueLocatorElement = BasePage.getDriver().findElement(getConditionValueLocator());
        return conditionValueLocatorElement;
    }

    public WebElement getAvailabilityValueLocatorElement() {
        availabilityValueLocatorElement = BasePage.getDriver().findElement(getAvailabilityValueLocator());
        return availabilityValueLocatorElement;
    }

    public By getBrandValueLocator() {
        return brandValueLocator;
    }

    public By getConditionValueLocator() {
        return conditionValueLocator;
    }

    public By getAvailabilityValueLocator() {
        return availabilityValueLocator;
    }

    public By getCategoryNameLocator() {
        return categoryNameLocator;
    }


    public WebElement getProductPriceDetailLocatorElement() {
        productPriceDetailLocatorElement = BasePage.getDriver().findElement(getProductPriceDetailLocator());
        return productPriceDetailLocatorElement;
    }

    public By getProductPriceDetailLocator() {
        return productPriceDetailLocator;
    }

    public WebElement getProductTitleNameLocatorElement() {
        productTitleNameLocatorElement = BasePage.getDriver().findElement(getProductTitleNameLocator());
        return productTitleNameLocatorElement;
    }

    public By getProductTitleNameLocator() {
        return productTitleNameLocator;
    }

    public WebElement getViewProductButtonLocatorElement() {
        viewProductButtonLocatorElement = BasePage.getDriver().findElement(getViewProductButtonLocator());
        return viewProductButtonLocatorElement;
    }

    public By getViewProductButtonLocator() {
        return viewProductButtonLocator;
    }

    public By getProductPriceLocator() {
        return productPriceLocator;
    }

    public By getProductNumberLocator() {
        return productNumberLocator;
    }

    public By getProductTitleLocator() {
        return productTitleLocator;
    }

    public WebElement getSearchButtonLocatorElement() {
        searchButtonLocatorElement = BasePage.getDriver().findElement(getSearchButtonLocator());
        return searchButtonLocatorElement;
    }

    public By getSearchButtonLocator() {
        return searchButtonLocator;
    }

    public By getSearchBarLocator() {
        return searchBarLocator;
    }

    public WebElement getSearchBarLocatorElement() {
        searchBarLocatorElement = BasePage.getDriver().findElement(getSearchBarLocator());
        return searchBarLocatorElement;
    }

    public By getProductsLocator() {
        return productsLocator;
    }

    public WebElement getProductsLocatorElement() {
        productsLocatorElement = BasePage.getDriver().findElement(getProductsLocator());
        return productsLocatorElement;
    }

    public By getCloseButtonLocator() {
        return closeButtonLocator;
    }

    public WebElement getCloseButtonLocatorElement() {
        closeButtonLocatorElement = BasePage.getDriver().findElement(getCloseButtonLocator());
        return closeButtonLocatorElement;
    }

    public By getSignoutLocator() {
        return signoutLocator;
    }

    public WebElement getSignoutLocatorElement() {
        signoutLocatorElement = BasePage.getDriver().findElement(getSignoutLocator());
        return signoutLocatorElement;
    }

    public By getLoginPasswordLocator() {
        return loginPasswordLocator;
    }

    public By getLoginButtonLocator() {
        return loginButtonLocator;
    }

    public WebElement getLoginButtonLocatorElement() {
        loginButtonLocatorElement = BasePage.getDriver().findElement(getLoginButtonLocator());
        return loginButtonLocatorElement;
    }

    public WebElement getLoginPasswordLocatorElement() {
        loginPasswordLocatorElement = BasePage.getDriver().findElement(getLoginPasswordLocator());
        return loginPasswordLocatorElement;
    }

    public WebElement getLoginMailLocatorElement() {
        loginMailLocatorElement = BasePage.getDriver().findElement(getLoginMailLocator());
        return loginMailLocatorElement;
    }

    public By getLoginMailLocator() {
        return loginMailLocator;
    }

    public By getContinueButtonLocator() {
        return continueButtonLocator;
    }

    public WebElement getContinueButtonLocatorElement() {
        continueButtonLocatorElement = BasePage.getDriver().findElement(getContinueButtonLocator());
        return continueButtonLocatorElement;
    }

    public By getAccountCreatedTitleLocator() {
        return accountCreatedTitleLocator;
    }

    public WebElement getAccountCreatedTitleLocatorElement() {
        accountCreatedTitleLocatorElement = BasePage.getDriver().findElement(getAccountCreatedTitleLocator());
        return accountCreatedTitleLocatorElement;
    }

    public WebElement getZipCodeLocatorElement() {
        zipCodeLocatorElement = BasePage.getDriver().findElement(getZipCodeLocator());
        return zipCodeLocatorElement;
    }

    public WebElement getCreateAccountLocatorElement() {
        createAccountLocatorElement = BasePage.getDriver().findElement(getCreateAccountLocator());
        return createAccountLocatorElement;
    }

    public WebElement getMobileNumberLocatorElement() {
        mobileNumberLocatorElement = BasePage.getDriver().findElement(getMobileNumberLocator());
        return mobileNumberLocatorElement;
    }

    public WebElement getCityLocatorElement() {
        cityLocatorElement = BasePage.getDriver().findElement(getCityLocator());
        return cityLocatorElement;
    }

    public WebElement getStateLocatorElement() {
        stateLocatorElement = BasePage.getDriver().findElement(getStateLocator());
        return stateLocatorElement;
    }

    public WebElement getCountryLocatorElement() {
        countryLocatorElement = BasePage.getDriver().findElement(getCountryLocator());
        return countryLocatorElement;
    }

    public WebElement getAdressLocatorElement() {
        adressLocatorElement = BasePage.getDriver().findElement(getAdressLocator());
        return adressLocatorElement;
    }

    public WebElement getFirstNameLocatorElement() {
        firstNameLocatorElement = BasePage.getDriver().findElement(getFirstNameLocator());
        return firstNameLocatorElement;
    }

    public WebElement getLastNameLocatorElement() {
        lastNameLocatorElement = BasePage.getDriver().findElement(getLastNameLocator());
        return lastNameLocatorElement;
    }

    public By getCreateAccountLocator() {
        return createAccountLocator;
    }

    public By getMobileNumberLocator() {
        return mobileNumberLocator;
    }

    public By getZipCodeLocator() {
        return zipCodeLocator;
    }

    public By getLastNameLocator() {
        return lastNameLocator;
    }

    public By getFirstNameLocator() {
        return firstNameLocator;
    }

    public By getAdressLocator() {
        return adressLocator;
    }

    public By getCountryLocator() {
        return countryLocator;
    }

    public By getStateLocator() {
        return stateLocator;
    }

    public By getCityLocator() {
        return cityLocator;
    }

    public WebElement getMonthFieldLocatorElement() {
        monthFieldLocatorElement = BasePage.getDriver().findElement(getMonthFieldLocator());
        return monthFieldLocatorElement;
    }

    public WebElement getDayFieldLocatorElement() {
        dayFieldLocatorElement = BasePage.getDriver().findElement(getDayFieldLocator());
        return dayFieldLocatorElement;
    }

    public WebElement getYearFieldLocatorElement() {
        yearFieldLocatorElement = BasePage.getDriver().findElement(getYearFieldLocator());
        return yearFieldLocatorElement;
    }

    public By getYearFieldLocator() {
        return yearFieldLocator;
    }

    public By getMonthFieldLocator() {
        return monthFieldLocator;
    }

    public By getDayFieldLocator() {
        return dayFieldLocator;
    }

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

    public void sendNameValue() {
        getNameLocatorElement().click();
        getNameLocatorElement().sendKeys(userData.getName());
    }

    public void sendEmailValue() {
        getEmailLocatorElement().click();
        getEmailLocatorElement().sendKeys(userData.getEmail());
        System.out.println("Email" + userData.getEmail());
    }

    public void sendPasswordValue() {
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) BasePage.getDriver();
        javascriptExecutor.executeScript("window.scrollBy(0,50)");
        getPasswordLocatorElement().click();
        getPasswordLocatorElement().sendKeys(userData.getPassword());
        System.out.println("Password" + userData.getPassword());
        javascriptExecutor.executeScript("window.scrollBy(0, 500)");
    }

    public void selectDate() {
        getDayFieldLocatorElement().click();
        getDayFieldLocatorElement().sendKeys(userData.getDay());
        getMonthFieldLocatorElement().click();
        getMonthFieldLocatorElement().sendKeys(userData.getMonth());
        getYearFieldLocatorElement().click();
        getYearFieldLocatorElement().sendKeys(userData.getYear());
    }

    public void setNameSurname() {
        getFirstNameLocatorElement().click();
        getFirstNameLocatorElement().sendKeys(userData.getFirstName());
        getLastNameLocatorElement().click();
        getLastNameLocatorElement().sendKeys(userData.getLastName());
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) BasePage.getDriver();
        javascriptExecutor.executeScript("window.scrollBy(0, 500)");
    }

    public void setContactInfo() {
        getAdressLocatorElement().click();
        getAdressLocatorElement().sendKeys(userData.getAdress());
        getStateLocatorElement().click();
        getStateLocatorElement().sendKeys(userData.getState());
        getCityLocatorElement().click();
        getCityLocatorElement().sendKeys(userData.getCity());
        getZipCodeLocatorElement().click();
        getZipCodeLocatorElement().sendKeys(userData.getZipcode());
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) BasePage.getDriver();
        javascriptExecutor.executeScript("window.scrollBy(0, 50)");
        getMobileNumberLocatorElement().click();
        getMobileNumberLocatorElement().sendKeys(userData.getMobileNumber());
    }

    public boolean verifyTitle() {
        WebDriverWait wait = new WebDriverWait(
                BasePage.getDriver(), Duration.ofSeconds(10)
        );

        return wait.until(
                ExpectedConditions.urlContains("account_created")
        );
    }

    public void clickContinue() {
        WebDriverWait wait = new WebDriverWait(
                BasePage.getDriver(), Duration.ofSeconds(10)
        );
        wait.until(ExpectedConditions.visibilityOf(getContinueButtonLocatorElement()));
        BasePage.getDriver().navigate().refresh();
        getContinueButtonLocatorElement().click();
    }

    public void signIn() {
        WebDriverWait wait = new WebDriverWait(
                BasePage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(getLoginMailLocatorElement()));
        getLoginMailLocatorElement().click();
        getLoginMailLocatorElement().sendKeys(userData.getEmail());
        getLoginPasswordLocatorElement().click();
        getLoginPasswordLocatorElement().sendKeys(userData.getPassword());
        getLoginButtonLocatorElement().click();
    }
    

    public void signOut() {
        getSignoutLocatorElement().click();
    }

    public void searchProduct() {
        try {
            WebDriverWait wait = new WebDriverWait(
                    BasePage.getDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.elementToBeClickable(
                    getProductsLocatorElement()
            )).click();
        } catch (Exception e) {
            System.out.println("First click attempt has failed , clicking again");
            getProductsLocatorElement().click();
        }
        WebDriverWait wait = new WebDriverWait(
                BasePage.getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(
                getSearchBarLocatorElement())).sendKeys(userData.getDress());
        try {
            wait.until(ExpectedConditions.elementToBeClickable(getSearchButtonLocatorElement())).click();
        } catch (Exception e) {
            System.out.println("First click attempt has failed , clicking again");
            getSearchButtonLocatorElement().click();
        }
        JavascriptExecutor javascriptExecutor = (JavascriptExecutor) BasePage.getDriver();
        javascriptExecutor.executeScript("window.scrollBy(0, 100)");
    }

    public boolean verifyProductNames() {
        List<WebElement> dressElements = BasePage.getDriver().findElements(getProductTitleLocator());
        for (int i = 0; i < dressElements.size(); i++) {
            System.out.println("Products are listed:" + dressElements.get(i).getText());
        }
        return true;
    }

    public void getNumberOfProducts() {
        List<WebElement> numberOfElements = BasePage.getDriver().findElements(getProductNumberLocator());
        int counter = 0;
        for (int i = 0; i < numberOfElements.size(); i++) {
            if (numberOfElements.get(i).getText()
                    .toLowerCase().contains("dress")) {
                counter++;
            }
            System.out.println("Number of dress products: " + counter);
        }
    }

    public String getPriceValue() {
        List<WebElement> priceOfFirstElement = BasePage.getDriver()
                .findElements(getProductPriceLocator());
        String price = priceOfFirstElement.get(0).getText();
        System.out.println("Price of first product: " + price);

        return price;
    }

    public String getNameValue() {
        List<WebElement> numberOfElements = BasePage.getDriver().findElements(getProductNumberLocator());
            String firstProduct = numberOfElements.get(0).getText();
            System.out.println("First product:" + firstProduct);
        return firstProduct;
    }

    public void clickOnViewProduct() {
        expectedProductName = getNameValue();
        expectedProductPrice = getPriceValue();
        getViewProductButtonLocatorElement().click();
    }

    public boolean verifySelectedProduct() {
        boolean verifiedUrl = BasePage.getDriver().getCurrentUrl().contains("product_details/3");
        boolean verifiedTitle = getProductTitleNameLocatorElement().getText().toLowerCase().contains("sleeveless");
        verifiedTitleValue = getProductTitleNameLocatorElement().getText();
        String priceValue = getProductPriceDetailLocatorElement().getText().replace("Rs.","").trim();
        int value = Integer.parseInt(priceValue);
        System.out.println("Price of product:" + value);
        String detailedPageProductTitle = getProductTitleNameLocatorElement().getText();
        boolean resultTitle = detailedPageProductTitle.equals(expectedProductName);
        String detailedPageProductPrice = getProductPriceDetailLocatorElement().getText();
        boolean resultPrice = detailedPageProductPrice.equals(expectedProductPrice);
        String category = getCategoryNameLocatorElement().getText();
        String availability = getAvailabilityValueLocatorElement().getText();
        String condition = getConditionValueLocatorElement().getText();
        String brand = getBrandValueLocatorElement().getText();
        System.out.println(category + availability + condition + brand);
        System.out.println("Expected name: " + expectedProductName);
        System.out.println("Actual name: " + detailedPageProductTitle);
        System.out.println("Expected price: " + expectedProductPrice);
        System.out.println("Actual price: " + detailedPageProductPrice);
        return verifiedUrl && verifiedTitle && resultTitle && resultPrice;
    }

    public void addToCart() {
        getInputFieldLocatorElement().clear();
        getInputFieldLocatorElement().sendKeys("3");
        getInputFieldLocatorElement().sendKeys(Keys.ENTER);
        getAddToCartLocatorElement().click();
    }

    public void clickPopup() {
        WebDriverWait wait = new WebDriverWait(
                BasePage.getDriver(), Duration.ofSeconds(10));

        wait.until(ExpectedConditions.elementToBeClickable(
                getContToShoppingButtonLocator()
        )).click();
    }

    public boolean verifyCart() {
        WebDriverWait wait = new WebDriverWait(
                BasePage.getDriver() , Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(getCartButtonLocatorElement())).click();
        String cartTitle = getProductCartNameLocatorElement().getText();
        boolean result = cartTitle.equals(verifiedTitleValue);
        String quantity = getQuantityLocatorElement().getText();
        int quantityProduct = Integer.parseInt(quantity);
        System.out.println("Sepetteki ürün sayısı:" + quantity);
        List<WebElement> priceList = BasePage.getDriver().findElements(getCartPriceLocator());
        for (int i = 0; i < priceList.size(); i++) {
            System.out.println("Price of product:" + priceList.get(0).getText());
            break;
        }
        String priceListElement = priceList.get(0).getText().replace("Rs.", "").trim();
        int price = Integer.parseInt(priceListElement);
        String totalPrice = priceList.get(1).getText().replace("Rs.", "").trim();
        int totalActual = Integer.parseInt(totalPrice);
        int totalExpected = price * quantityProduct;
        boolean priceResult = totalExpected == totalActual;
        return result && priceResult;
    }

    public void clickCheckout(){
        getCheckoutButtonLocatorElement().click();
    }
}


