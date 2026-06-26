package Tests;

import PageObjects.LoginPage;
import PageObjects.RegistrationPage;
import io.restassured.response.Response;
import model.CreatedUserCredentials;
import model.User;
import model.UserLoginData;
import org.junit.After;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import service.UserClient;
import service.UserGenerator;
import utils.BaseTest;
import utils.FactoryDriver;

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
    public void successfulRegistrationTest() {
        WebDriver driver = factoryDriver.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openRegistrationPage();
        registrationPage.setRegistrationInfo(createdUser.getUser().getName(), createdUser.getUser().getEmail(), createdUser.getUser().getPassword());
        registrationPage.clickRegisterButton();

        UserClient userClient = new UserClient(); // логин и извлечение токена для последующего удаления
        UserLoginData loginData = UserLoginData.getUserData(user); // email, password
        Response loginResponse = userClient.login(loginData);
        loginResponse.then().statusCode(200);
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
        deleteResponse.then().statusCode(202);
        System.out.println("User was deleted");
    }
}
