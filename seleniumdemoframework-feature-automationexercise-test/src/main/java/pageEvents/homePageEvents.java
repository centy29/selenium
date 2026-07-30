package pageEvents;

import org.openqa.selenium.WebDriver;
import pageObjects.homePageElements;
import utils.ElementFetch;

public class homePageEvents {
    private WebDriver driver;
    private homePageElements elements;
    private ElementFetch elementFetch;

    public homePageEvents(WebDriver driver) {
        this.driver = driver;
        this.elements = new homePageElements(driver);
        this.elementFetch = new ElementFetch(driver);
    }

    public boolean isHomePageVisible() {
        return elementFetch.isElementDisplayed(elements.homePageLogo);
    }

    public void clickSignupLogin() {
        elementFetch.click(elements.signupLoginLink);
    }

    public boolean isLoggedInAs(String username) {
        String text = elementFetch.getText(elements.loggedInAsLabel);
        return text.contains("Logged in as " + username);
    }

    public void clickDeleteAccount() {
        elementFetch.click(elements.deleteAccountLink);
    }
}