package ru.stellarburgers.tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import ru.stellarburgers.pages.HomePage;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import ru.stellarburgers.BaseTest;
import ru.stellarburgers.utils.FactoryDriver;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();


    @Test
    @DisplayName("Constructor: switching to 'Sauces' section and verifying its active state")
    @Description("Test verifies the UI behavior of the burger constructor navigation tabs")
    public void switchToSaucesSectionTest() {
        WebDriver driver = factoryDriver.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.clickSaucesSection();
        homePage.isSectionActive("Соусы");
        assertTrue("Не активна вкладка 'Соусы'", homePage.isSectionActive("Соусы"));
    }

    @Test
    @DisplayName("Constructor: switching to 'Buns' section and verifying its active state")
    @Description("Test verifies the UI behavior of the burger constructor navigation tabs")
    public void switchToBunsSectionTest() {
        WebDriver driver = factoryDriver.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.clickSaucesSection();
        homePage.clickBunsSection();
        homePage.isSectionActive("Булки");
        assertTrue("Не активна вкладка 'Булки'", homePage.isSectionActive("Булки"));
    }

    @Test
    @DisplayName("Constructor: switching to 'Fillings' sections and verifying its active state")
    @Description("Test verifies the UI behavior of the burger constructor navigation tabs")
    public void switchToFillingsSectionTest() {
        WebDriver driver = factoryDriver.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.clickFillingsSection();
        homePage.isSectionActive("Начинки");
        assertTrue("Не активна вкладка 'Начинки'", homePage.isSectionActive("Начинки"));
    }
}
