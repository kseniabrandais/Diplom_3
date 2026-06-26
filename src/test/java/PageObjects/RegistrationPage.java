package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import utils.Urls;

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

    public void openRegistrationPage() {
        driver.get(REGISTRATION_URL);
    }

    public void setNameField(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    public void setEmailField(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    public void setPasswordField(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void setRegistrationInfo(String name, String email, String password) {
        setNameField(name);
        setEmailField(email);
        setPasswordField(password);
    }

    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    public boolean isPasswordErrorVisible() {
        try {
            WebElement element = driver.findElement(errorPasswordMessage);
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickLoginButton() {
        driver.findElement(loginButtonRegistrationPage).click();
    }
}
