package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePageElements {
    public homePageElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "img[alt='Website for automation practice']")
    public WebElement homePageLogo;

    @FindBy(linkText = "Signup / Login")
    public WebElement signupLoginLink;

    @FindBy(xpath = "//a[contains(text(),'Logged in as')]")
    public WebElement loggedInAsLabel;

    @FindBy(linkText = "Delete Account")
    public WebElement deleteAccountLink;
}