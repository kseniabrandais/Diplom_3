package ru.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.stellarburgers.utils.Urls;

import java.time.Duration;

public class LoginPage extends Urls {

    private WebDriver driver;

    private final By loginFormText = By.xpath("//div//h2[text() = 'Вход']");
    private final By emailField = By.xpath("//label[contains(text(), 'Email')]/following-sibling::input");
    private final By passwordField = By.xpath("//label[contains(text(), 'Пароль')]/following-sibling::input");
    private final By loginButton = By.cssSelector("[class='button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_medium__3zxIa']");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        waitForPageToLoad();
    }

    @Step("Check the Login Page is loaded")
    public void waitForPageToLoad() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(loginFormText));
    }

    @Step("Fill in the email field")
    public void setEmailField(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Fill in the password field")
    public void setPasswordField(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Fill in the information for login: email and password")
    public void setLoginInfo(String email, String password) {
        setEmailField(email);
        setPasswordField(password);
    }

    @Step("Click on the Login button")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }
}
