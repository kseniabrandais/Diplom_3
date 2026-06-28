package ru.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import ru.stellarburgers.pages.LoginPage;
import ru.stellarburgers.pages.RegistrationPage;
import io.restassured.response.Response;
import ru.stellarburgers.model.CreatedUserCredentials;
import ru.stellarburgers.model.User;
import ru.stellarburgers.model.UserLoginData;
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

public class SuccessfulRegistrationTest extends BaseTest {

    private User user;
    private CreatedUserCredentials createdUser;

    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();


    @Before
    public void userSetUp() {
        user = UserGenerator.randomUser(); // email, password, name
        createdUser = new CreatedUserCredentials(); // user, accessToken
        createdUser.setUser(user);
        System.out.println("Сгенерирован пользователь для теста: " + createdUser.getUser().getEmail());
    }

    @Test
    @DisplayName("Registration: successful user registration with valid data")
    @Description("This test verifies the complete successful registration flow for a new user")
    public void successfulRegistrationTest() {
        WebDriver driver = factoryDriver.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openRegistrationPage();
        registrationPage.setRegistrationInfo(createdUser.getUser().getName(), createdUser.getUser().getEmail(), createdUser.getUser().getPassword());
        registrationPage.clickRegisterButton();

        UserClient userClient = new UserClient(); // логин и извлечение токена для последующего удаления
        UserLoginData loginData = UserLoginData.getUserData(user); // email, password
        Response loginResponse = userClient.login(loginData);
        loginResponse.then().statusCode(SC_OK);
        System.out.println("User was logged in");
        String accessToken = loginResponse.path("accessToken");
        createdUser.setAccessToken(accessToken);

        LoginPage loginPage = new LoginPage(driver); // проверка UI
        loginPage.waitForPageToLoad();
    }

    @After
    public void deleteCreatedUserAfterTest() {
        if (createdUser == null || createdUser.getAccessToken() == null) {
            System.out.println("Skipping deletion because user was not created");
            return;
        }
        UserClient userClient = new UserClient();
        String tokenToUse = createdUser.getAccessToken();
        Response deleteResponse = userClient.delete(tokenToUse);
        deleteResponse.then().statusCode(SC_ACCEPTED);
        System.out.println("User was deleted");
    }
}
