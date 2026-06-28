package ru.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import ru.stellarburgers.utils.Urls;

public class RegistrationPage extends Urls {

    private WebDriver driver;

    private final By nameField = By.xpath("//label[contains(text(), 'Имя')]/following-sibling::input");
    private final By emailField = By.xpath("//label[contains(text(), 'Email')]/following-sibling::input");
    private final By passwordField = By.xpath("//label[contains(text(), 'Пароль')]/following-sibling::input");
    private final By registerButton = By.cssSelector("[class='button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_medium__3zxIa']");
    private final By loginButtonRegistrationPage = By.cssSelector("a[href='/login']");
    private final By errorPasswordMessage = By.cssSelector("p.input__error");

    public RegistrationPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Open the Registration Page")
    public void openRegistrationPage() {
        driver.get(REGISTRATION_URL);
    }

    @Step("Fill in the Name field")
    public void setNameField(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Fill in the Email field")
    public void setEmailField(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Fill in the Password field")
    public void setPasswordField(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Fill in the information for registration: name, email, password")
    public void setRegistrationInfo(String name, String email, String password) {
        setNameField(name);
        setEmailField(email);
        setPasswordField(password);
    }

    @Step("Click on the Register button")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Check if the message about password error is visible")
    public boolean isPasswordErrorVisible() {
        try {
            WebElement element = driver.findElement(errorPasswordMessage);
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    @Step("Click on the Login button")
    public void clickLoginButton() {
        driver.findElement(loginButtonRegistrationPage).click();
    }
}
