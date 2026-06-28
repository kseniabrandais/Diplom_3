package ru.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import ru.stellarburgers.pages.ForgotPasswordPage;
import ru.stellarburgers.pages.HomePage;
import ru.stellarburgers.pages.LoginPage;
import ru.stellarburgers.pages.RegistrationPage;
import io.restassured.response.Response;
import ru.stellarburgers.model.CreateUserResponse;
import ru.stellarburgers.model.User;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.stellarburgers.service.UserClient;
import ru.stellarburgers.service.UserGenerator;
import ru.stellarburgers.BaseTest;
import ru.stellarburgers.utils.FactoryDriver;
import static org.apache.http.HttpStatus.*;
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
                .statusCode(SC_OK);
    }

    @Test
    @DisplayName("Check login via Login Account button on the Home Page")
    @Description("Login test from different entry points of the web app")
    public void loginViaHomePageLoginAccountButtonTest() {
        WebDriver driver = factoryDriver.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.clickLoginIntoAccountButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPageToLoad();
        loginPage.setLoginInfo(user.getEmail(), user.getPassword());
        loginPage.clickLoginButton();
        homePage.clickPersonalAccountButton();
        String expectedNameText = homePage.getCreatedUserName();
        String actualNameText = user.getName();
        assertEquals(expectedNameText, actualNameText);
    }

    @Test
    @DisplayName("Check login via Personal Account button on the Home Page")
    @Description("Login test from different entry points of the web app")
    public void loginViaHomePagePersonalAccountButtonTest() {
        WebDriver driver = factoryDriver.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.clickPersonalAccountButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPageToLoad();
        loginPage.setLoginInfo(user.getEmail(), user.getPassword());
        loginPage.clickLoginButton();
        homePage.clickPersonalAccountButton();
        String expectedNameText = homePage.getCreatedUserName();
        String actualNameText = user.getName();
        assertEquals(expectedNameText, actualNameText);
    }

    @Test
    @DisplayName("Check login via Login button on the Registration Page")
    @Description("Login test from different entry points of the web app")
    public void loginViaRegistrationPageLoginButtonTest() {
        WebDriver driver = factoryDriver.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openRegistrationPage();
        registrationPage.clickLoginButton();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPageToLoad();
        loginPage.setLoginInfo(user.getEmail(), user.getPassword());
        loginPage.clickLoginButton();
        HomePage homePage = new HomePage(driver);
        homePage.clickPersonalAccountButton();
        String expectedNameText = homePage.getCreatedUserName();
        String actualNameText = user.getName();
        assertEquals(expectedNameText, actualNameText);
    }

    @Test
    @DisplayName("Check login via Login button on the Forgot Password Page")
    @Description("Login test from different entry points of the web app")
    public void loginViaForgotPasswordPageLoginButtonTest() {
        WebDriver driver = factoryDriver.getDriver();
        ForgotPasswordPage forgotPasswordPage = new ForgotPasswordPage(driver);
        forgotPasswordPage.openForgotPasswordPage();
        forgotPasswordPage.clickLoginPasswordPage();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.waitForPageToLoad();
        loginPage.setLoginInfo(user.getEmail(), user.getPassword());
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
