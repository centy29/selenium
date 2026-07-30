package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class accountCreatedPageElements {
    public accountCreatedPageElements(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='Account Created!']")
    public WebElement accountCreatedHeader;

    @FindBy(css = "a[data-qa='continue-button']")
    public WebElement continueButton;
}