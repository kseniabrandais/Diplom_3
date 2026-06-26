package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Urls;

public class ForgotPasswordPage extends Urls {

    private WebDriver driver;

    private final By loginForgotPassword = By.cssSelector("a[href='/login']");

    public ForgotPasswordPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openForgotPasswordPage() {
        driver.get(FORGOT_PASSWORD_URL);
    }

    public LoginPage clickLoginPasswordPage() {
        driver.findElement(loginForgotPassword).click();
        return new LoginPage(driver);
    }
}
