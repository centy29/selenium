package pageEvents;

import org.openqa.selenium.WebDriver;
import pageObjects.accountCreationPageElements;
import utils.ElementFetch;

public class accountCreationPageEvents {
    private WebDriver driver;
    private accountCreationPageElements elements;
    private ElementFetch elementFetch;

    public accountCreationPageEvents(WebDriver driver) {
        this.driver = driver;
        this.elements = new accountCreationPageElements(driver);
        this.elementFetch = new ElementFetch(driver);
    }

    public boolean isEnterAccountInfoVisible() {
        return elementFetch.isElementDisplayed(elements.enterAccountInfoHeader);
    }

    public void selectTitle(String title) {
        if (title.equalsIgnoreCase("Mr")) {
            elementFetch.click(elements.titleMr);
        } else if (title.equalsIgnoreCase("Mrs")) {
            elementFetch.click(elements.titleMrs);
        }
    }

    public void enterName(String name) {
        elementFetch.sendKeys(elements.nameField, name);
    }

    public void enterEmail(String email) {
        elementFetch.sendKeys(elements.emailField, email);
    }

    public void enterPassword(String password) {
        elementFetch.sendKeys(elements.passwordField, password);
    }

    public void selectDateOfBirth(String day, String month, String year) {
        elementFetch.selectByVisibleText(elements.daysDropdown, day);
        elementFetch.selectByVisibleText(elements.monthsDropdown, month);
        elementFetch.selectByVisibleText(elements.yearsDropdown, year);
    }

    public void checkNewsletter() {
        elementFetch.click(elements.newsletterCheckbox);
    }

    public void checkSpecialOffers() {
        elementFetch.click(elements.specialOffersCheckbox);
    }

    public void enterFirstName(String firstName) {
        elementFetch.sendKeys(elements.firstNameField, firstName);
    }

    public void enterLastName(String lastName) {
        elementFetch.sendKeys(elements.lastNameField, lastName);
    }

    public void enterCompany(String company) {
        elementFetch.sendKeys(elements.companyField, company);
    }

    public void enterAddress(String address) {
        elementFetch.sendKeys(elements.addressField, address);
    }

    public void enterAddress2(String address2) {
        elementFetch.sendKeys(elements.address2Field, address2);
    }

    public void selectCountry(String country) {
        elementFetch.selectByVisibleText(elements.countryDropdown, country);
    }

    public void enterState(String state) {
        elementFetch.sendKeys(elements.stateField, state);
    }

    public void enterCity(String city) {
        elementFetch.sendKeys(elements.cityField, city);
    }

    public void enterZipcode(String zipcode) {
        elementFetch.sendKeys(elements.zipcodeField, zipcode);
    }

    public void enterMobileNumber(String mobile) {
        elementFetch.sendKeys(elements.mobileNumberField, mobile);
    }

    public void clickCreateAccount() {
        elementFetch.click(elements.createAccountButton);
    }
}