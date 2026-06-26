package Tests;

import PageObjects.ForgotPasswordPage;
import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.RegistrationPage;
import io.restassured.response.Response;
import model.CreateUserResponse;
import model.User;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import service.UserClient;
import service.UserGenerator;
import utils.BaseTest;
import utils.FactoryDriver;

import static org.junit.Assert.assertEquals;

public class LoginTest extends BaseTest {

    private User user;
    private CreateUserResponse createdUserData;

    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();

    @Before
    public void userSetUp() {
        user = UserGenerator.randomUser();
        UserClient userClient = new UserClient();
        Response createResponse = userClient.create(user);
        createdUserData = createResponse.as(CreateUserResponse.class);
        createResponse.then()
                .statusCode(200);
    }

    @Test
    public void loginViaHomePageLoginAccountButtonTest() {
        WebDriver driver = factoryDriver.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.clickLoginIntoAccountButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPageToLoad();
        loginPage.setRegistrationInfo(user.getEmail(), user.getPassword());
        loginPage.clickLoginButton();
        homePage.clickPersonalAccountButton();
        String expectedNameText = homePage.getCreatedUserName();
        String actualNameText = user.getName();
        assertEquals(expectedNameText, actualNameText);
    }

    @Test
    public void loginViaHomePagePersonalAccountButtonTest() {
        WebDriver driver = factoryDriver.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.clickPersonalAccountButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPageToLoad();
        loginPage.setRegistrationInfo(user.getEmail(), user.getPassword());
        loginPage.clickLoginButton();
        homePage.clickPersonalAccountButton();
        String expectedNameText = homePage.getCreatedUserName();
        String actualNameText = user.getName();
        assertEquals(expectedNameText, actualNameText);
    }

    @Test
    public void loginViaRegistrationPageLoginButtonTest() {
        WebDriver driver = factoryDriver.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openRegistrationPage();
        registrationPage.clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPageToLoad();
        loginPage.setRegistrationInfo(user.getEmail(), user.getPassword());
        loginPage.clickLoginButton();
        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton();
        String expectedNameText = homePage.getCreatedUserName();
        String actualNameText = user.getName();
        assertEquals(expectedNameText, actualNameText);
    }

    @Test
    public void loginViaForgotPasswordPageLoginButtonTest() {
        WebDriver driver = factoryDriver.getDriver();
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.openForgotPasswordPage();
        forgotPasswordPage.clickLoginPasswordPage();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPageToLoad();
        loginPage.setRegistrationInfo(user.getEmail(), user.getPassword());
        loginPage.clickLoginButton();
        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton();
        String expectedNameText = homePage.getCreatedUserName();
        String actualNameText = user.getName();
        assertEquals(expectedNameText, actualNameText);
    }

    @After
    public void deleteCreatedUserAfterTest() {
        if (createdUserData == null || createdUserData.getAccessToken() == null) {
            System.out.println("Skipping deletion because user was not created");
            return;
        }
        UserClient userClient = new UserClient();
        String tokenToUse = createdUserData.getAccessToken();
        userClient.delete(tokenToUse);
    }
}
