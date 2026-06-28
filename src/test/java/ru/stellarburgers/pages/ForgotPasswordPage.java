package ru.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import ru.stellarburgers.utils.Urls;

public class ForgotPasswordPage extends Urls {

    private WebDriver driver;

    private final By loginForgotPassword = By.cssSelector("a[href='/login']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open Forgot password page")
    public void openForgotPasswordPage() {
        driver.get(FORGOT_PASSWORD_URL);
    }

    @Step("Click Login button on the Forgot password page")
    public LoginPage clickLoginPasswordPage() {
        driver.findElement(loginForgotPassword).click();
        return new LoginPage(driver);
    }
}
