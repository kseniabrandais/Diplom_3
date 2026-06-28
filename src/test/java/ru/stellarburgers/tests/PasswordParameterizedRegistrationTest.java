package ru.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import ru.stellarburgers.pages.LoginPage;
import ru.stellarburgers.pages.RegistrationPage;
import io.restassured.response.Response;
import ru.stellarburgers.model.CreatedUserCredentials;
import ru.stellarburgers.model.User;
import ru.stellarburgers.model.UserLoginData;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import ru.stellarburgers.service.UserClient;
import ru.stellarburgers.service.UserGenerator;
import ru.stellarburgers.BaseTest;
import ru.stellarburgers.utils.FactoryDriver;
import ru.stellarburgers.utils.RandomGenerator;
import static org.apache.http.HttpStatus.*;

@RunWith(Parameterized.class)
public class PasswordParameterizedRegistrationTest extends BaseTest {

    private User user;
    private CreatedUserCredentials createdUser;
    private final int passwordLength;
    private final boolean showError;

    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();

    public PasswordParameterizedRegistrationTest(int passwordLength, boolean showError) {
        this.passwordLength = passwordLength;
        this.showError = showError;
    }

    @Parameterized.Parameters(name = "Тестовые данные: {0}, {1}, {2}, {3}, {4}")
    public static Object[][] getUserTestData() {
        return new Object[][]{
                {1, true},
                {5, true},
                {6, false},
                {7, false},
                {15, false}
        };
    }

    @Before
    public void userSetUp() {
        user = UserGenerator.randomUser();
        createdUser = new CreatedUserCredentials();
        createdUser.setUser(user);
        System.out.println("Длина: " + passwordLength + ", Ожидается ошибка: " + showError);
    }

    @Test
    @DisplayName("Check password validation error when min required length is 6 characters")
    @Description("Test verifies that the system rejects user registration when the password length is less than the minimum allowed")
    public void passwordValidationRegistrationTest() {
        WebDriver driver = factoryDriver.getDriver();
        RegistrationPage registrationPage = new RegistrationPage(driver);
        registrationPage.openRegistrationPage();
        String testPassword = RandomGenerator.randomString(passwordLength);
        registrationPage.setRegistrationInfo(user.getName(), user.getEmail(), testPassword);
        registrationPage.clickRegisterButton();

        boolean isErrorVisible = registrationPage.isPasswordErrorVisible();
        if (showError) {
            Assert.assertTrue(isErrorVisible);
        } else {
            Assert.assertFalse(isErrorVisible);

            user.setPassword(testPassword);
            UserClient userClient = new UserClient(); // логин и извлечение токена для последующего удаления
            UserLoginData loginData = UserLoginData.getUserData(user);
            Response loginResponse = userClient.login(loginData);
            loginResponse.then().statusCode(SC_OK);
            String accessToken = loginResponse.path("accessToken");
            createdUser.setAccessToken(accessToken);

            LoginPage loginPage = new LoginPage(driver); // проверка UI
            loginPage.waitForPageToLoad();
        }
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
