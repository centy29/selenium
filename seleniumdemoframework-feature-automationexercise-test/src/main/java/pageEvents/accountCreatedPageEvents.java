package pageEvents;

import org.openqa.selenium.WebDriver;
import pageObjects.accountCreatedPageElements;
import utils.ElementFetch;

public class accountCreatedPageEvents {
    private WebDriver driver;
    private accountCreatedPageElements elements;
    private ElementFetch elementFetch;

    public accountCreatedPageEvents(WebDriver driver) {
        this.driver = driver;
        this.elements = new accountCreatedPageElements(driver);
        this.elementFetch = new ElementFetch(driver);
    }

    public boolean isAccountCreatedVisible() {
        return elementFetch.isElementDisplayed(elements.accountCreatedHeader);
    }

    public void clickContinue() {
        elementFetch.click(elements.continueButton);
    }
}