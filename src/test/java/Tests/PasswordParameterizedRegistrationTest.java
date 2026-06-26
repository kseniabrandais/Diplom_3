package Tests;

import PageObjects.LoginPage;
import PageObjects.RegistrationPage;
import io.restassured.response.Response;
import model.CreatedUserCredentials;
import model.User;
import model.UserLoginData;
import org.junit.*;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import service.UserClient;
import service.UserGenerator;
import utils.BaseTest;
import utils.FactoryDriver;
import utils.RandomGenerator;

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

    @Parameterized.Parameters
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
            loginResponse.then().statusCode(200);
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
        deleteResponse.then().statusCode(202);
        System.out.println("User was deleted");
    }
}
