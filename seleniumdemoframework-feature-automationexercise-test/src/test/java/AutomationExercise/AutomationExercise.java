package AutomationExercise;

import base.BaseTest;
import pageEvents.*;
import utils.Constants;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AutomationExercise extends BaseTest {

    @Test
    public void registerUserTest() {
        // 1. Launch browser (done in BaseTest @BeforeMethod)
        // 2. Navigate to url
        driver.get(Constants.BASE_URL);

        // 3. Verify home page is visible
        homePageEvents homePage = new homePageEvents(driver);
        Assert.assertTrue(homePage.isHomePageVisible(), "Home page not visible");

        // 4. Click on 'Signup / Login' button
        homePage.clickSignupLogin();

        // 5. Verify 'New User Signup!' is visible
        signupPageEvents signupPage = new signupPageEvents(driver);
        Assert.assertTrue(signupPage.isNewUserSignupVisible(), "'New User Signup!' not visible");

        // 6. Enter name and email address
        String name = "John Doe";
        String email = "john.doe" + System.currentTimeMillis() + "@example.com";
        signupPage.enterName(name);
        signupPage.enterEmail(email);

        // 7. Click 'Signup' button
        signupPage.clickSignup();

        // 8. Verify 'ENTER ACCOUNT INFORMATION' is visible
        accountCreationPageEvents accountPage = new accountCreationPageEvents(driver);
        Assert.assertTrue(accountPage.isEnterAccountInfoVisible(), "'ENTER ACCOUNT INFORMATION' not visible");

        // 9. Fill details
        accountPage.selectTitle("Mr");
        accountPage.enterName(name);
        accountPage.enterEmail(email);
        accountPage.enterPassword("Test@123");
        accountPage.selectDateOfBirth("10", "May", "1990");

        // 10. & 11. Checkboxes
        accountPage.checkNewsletter();
        accountPage.checkSpecialOffers();

        // 12. Fill address details
        accountPage.enterFirstName("John");
        accountPage.enterLastName("Doe");
        accountPage.enterCompany("ACME");
        accountPage.enterAddress("123 Main St");
        accountPage.enterAddress2("Apt 4B");
        accountPage.selectCountry("United States");
        accountPage.enterState("California");
        accountPage.enterCity("Los Angeles");
        accountPage.enterZipcode("90001");
        accountPage.enterMobileNumber("1234567890");

        // 13. Click Create Account
        accountPage.clickCreateAccount();

        // 14. Verify 'ACCOUNT CREATED!' is visible
        accountCreatedPageEvents createdPage = new accountCreatedPageEvents(driver);
        Assert.assertTrue(createdPage.isAccountCreatedVisible(), "'ACCOUNT CREATED!' not visible");

        // 15. Click Continue
        createdPage.clickContinue();

        // 16. Verify logged in as username
        homePage = new homePageEvents(driver);  // refresh page object
        Assert.assertTrue(homePage.isLoggedInAs(name), "Logged in as username not visible");

        // 17. Click Delete Account
        homePage.clickDeleteAccount();

        // 18. Verify 'ACCOUNT DELETED!' and click Continue
        accountDeletedPageEvents deletedPage = new accountDeletedPageEvents(driver);
        Assert.assertTrue(deletedPage.isAccountDeletedVisible(), "'ACCOUNT DELETED!' not visible");
        deletedPage.clickContinue();
    }
}