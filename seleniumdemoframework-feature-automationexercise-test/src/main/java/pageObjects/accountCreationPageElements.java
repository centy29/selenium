package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class accountCreationPageElements {
    public accountCreationPageElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='Enter Account Information']")
    public WebElement enterAccountInfoHeader;

    @FindBy(css = "input[value='Mr']")
    public WebElement titleMr;

    @FindBy(css = "input[value='Mrs']")
    public WebElement titleMrs;

    @FindBy(css = "input[data-qa='name']")
    public WebElement nameField;

    @FindBy(css = "input[data-qa='email']")
    public WebElement emailField;

    @FindBy(css = "input[data-qa='password']")
    public WebElement passwordField;

    @FindBy(css = "select[data-qa='days']")
    public WebElement daysDropdown;

    @FindBy(css = "select[data-qa='months']")
    public WebElement monthsDropdown;

    @FindBy(css = "select[data-qa='years']")
    public WebElement yearsDropdown;

    @FindBy(css = "input[data-qa='newsletter']")
    public WebElement newsletterCheckbox;

    @FindBy(css = "input[data-qa='optin']")
    public WebElement specialOffersCheckbox;

    @FindBy(css = "input[data-qa='first_name']")
    public WebElement firstNameField;

    @FindBy(css = "input[data-qa='last_name']")
    public WebElement lastNameField;

    @FindBy(css = "input[data-qa='company']")
    public WebElement companyField;

    @FindBy(css = "input[data-qa='address']")
    public WebElement addressField;

    @FindBy(css = "input[data-qa='address2']")
    public WebElement address2Field;

    @FindBy(css = "select[data-qa='country']")
    public WebElement countryDropdown;

    @FindBy(css = "input[data-qa='state']")
    public WebElement stateField;

    @FindBy(css = "input[data-qa='city']")
    public WebElement cityField;

    @FindBy(css = "input[data-qa='zipcode']")
    public WebElement zipcodeField;

    @FindBy(css = "input[data-qa='mobile_number']")
    public WebElement mobileNumberField;

    @FindBy(css = "button[data-qa='create-account']")
    public WebElement createAccountButton;
}