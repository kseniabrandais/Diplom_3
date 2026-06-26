package PageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.Urls;

import java.time.Duration;
import java.util.List;

public class HomePage extends Urls {

    private WebDriver driver;

    private final By loginIntoAccountButton = By.cssSelector("[class='button_button__33qZ0 button_button_type_primary__1O7Bx button_button_size_large__G21Vg']");
    private final By personalAccountButton = By.xpath("//a[@href='/account']");
    private final By createdUserNameField = By.cssSelector("input[name='Name']");

    private final By bunsSection = By.xpath("//div[contains(@class, 'tab_tab')]//span[text()='Булки']");
    private final By saucesSection = By.xpath("//div[contains(@class, 'tab_tab')]//span[text()='Соусы']");
    private final By fillingsSection = By.xpath("//div[contains(@class, 'tab_tab')]//span[text()='Начинки']");
    private final By activeSectionLocator = By.xpath("//div[contains(@class, 'tab_tab_type_current')]");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void openHomePage() {
        driver.get(BASE_URL);
    }

    public LoginPage clickLoginIntoAccountButton() {
        driver.findElement(loginIntoAccountButton).click();
        return new LoginPage(driver);
    }

    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    public String getCreatedUserName() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(createdUserNameField));
        return driver.findElement(createdUserNameField).getAttribute("value");
    }

    // методы для конструктора

    public void clickBunsSection() {
        driver.findElement(bunsSection).click();
    }

    public void clickSaucesSection() {
        driver.findElement(saucesSection).click();
    }

    public void clickFillingsSection() {
        driver.findElement(fillingsSection).click();
    }

    public boolean isSectionActive(String sectionName) {
        List<WebElement> activeTabs = driver.findElements(activeSectionLocator);
        if (activeTabs.isEmpty()) {
            return false;
        }
        String activeText = activeTabs.get(0).getText();
        return activeText.equals(sectionName);
    }
}
