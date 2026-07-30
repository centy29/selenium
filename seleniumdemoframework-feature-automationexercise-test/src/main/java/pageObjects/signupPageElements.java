package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class signupPageElements {
    public signupPageElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='New User Signup!']")
    public WebElement newUserSignupHeader;

    @FindBy(css = "input[data-qa='signup-name']")
    public WebElement nameInput;

    @FindBy(css = "input[data-qa='signup-email']")
    public WebElement emailInput;

    @FindBy(css = "button[data-qa='signup-button']")
    public WebElement signupButton;
}