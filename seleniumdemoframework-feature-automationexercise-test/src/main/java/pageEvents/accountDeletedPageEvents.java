package pageEvents;

import org.openqa.selenium.WebDriver;
import pageObjects.accountDeletedPageElements;
import utils.ElementFetch;

public class accountDeletedPageEvents {
    private WebDriver driver;
    private accountDeletedPageElements elements;
    private ElementFetch elementFetch;

    public accountDeletedPageEvents(WebDriver driver) {
        this.driver = driver;
        this.elements = new accountDeletedPageElements(driver);
        this.elementFetch = new ElementFetch(driver);
    }

    public boolean isAccountDeletedVisible() {
        return elementFetch.isElementDisplayed(elements.accountDeletedHeader);
    }

    public void clickContinue() {
        elementFetch.click(elements.continueButton);
    }
}