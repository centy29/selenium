package pageEvents;

import org.openqa.selenium.WebDriver;
import pageObjects.signupPageElements;
import utils.ElementFetch;

public class signupPageEvents {
    private WebDriver driver;
    private signupPageElements elements;
    private ElementFetch elementFetch;

    public signupPageEvents(WebDriver driver) {
        this.driver = driver;
        this.elements = new signupPageElements(driver);
        this.elementFetch = new ElementFetch(driver);
    }

    public boolean isNewUserSignupVisible() {
        return elementFetch.isElementDisplayed(elements.newUserSignupHeader);
    }

    public void enterName(String name) {
        elementFetch.sendKeys(elements.nameInput, name);
    }

    public void enterEmail(String email) {
        elementFetch.sendKeys(elements.emailInput, email);
    }

    public void clickSignup() {
        elementFetch.click(elements.signupButton);
    }
}