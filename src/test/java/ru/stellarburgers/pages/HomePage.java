package ru.stellarburgers.pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.stellarburgers.utils.Urls;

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

    @Step("Open Home page")
    public void openHomePage() {
        driver.get(BASE_URL);
    }

    @Step("Click Login into account button on the Home Page")
    public LoginPage clickLoginIntoAccountButton() {
        driver.findElement(loginIntoAccountButton).click();
        return new LoginPage(driver);
    }

    @Step("Click Personal Account button on the Home Page")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Get created user name from the field name in Personal Account")
    public String getCreatedUserName() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(createdUserNameField));
        return driver.findElement(createdUserNameField).getAttribute("value");
    }

    // методы для конструктора

    @Step("Click on the Buns section in the constructor")
    public void clickBunsSection() {
        driver.findElement(bunsSection).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(bunsSection));
    }

    @Step("Click on the Sauces section in the constructor")
    public void clickSaucesSection() {
        driver.findElement(saucesSection).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(saucesSection));
    }

    @Step("Click on the Fillings section in the constructor")
    public void clickFillingsSection() {
        driver.findElement(fillingsSection).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(fillingsSection));
    }

    @Step("Check if the clicked on section is active")
    public boolean isSectionActive(String sectionName) {
        List<WebElement> activeTabs = driver.findElements(activeSectionLocator);
        if (activeTabs.isEmpty()) {
            return false;
        }
        String activeText = activeTabs.get(0).getText();
        return activeText.equals(sectionName);
    }
}
