package Tests;

import PageObjects.HomePage;
import org.junit.Rule;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import utils.BaseTest;
import utils.FactoryDriver;

import static org.junit.Assert.assertTrue;

public class ConstructorTest extends BaseTest {

    @Rule
    public FactoryDriver factoryDriver = new FactoryDriver();


    @Test
    public void switchBetweenSectionsTest() throws InterruptedException {
        WebDriver driver = factoryDriver.getDriver();
        HomePage homePage = new HomePage(driver);
        homePage.openHomePage();
        homePage.clickSaucesSection();
        Thread.sleep(1000);
        homePage.isSectionActive("Соусы");
        assertTrue("Не активна вкладка 'Соусы'", homePage.isSectionActive("Соусы"));
        homePage.clickBunsSection();
        Thread.sleep(1000);
        homePage.isSectionActive("Булки");
        assertTrue("Не активна вкладка 'Булки'", homePage.isSectionActive("Булки"));
        homePage.clickFillingsSection();
        Thread.sleep(1000);
        homePage.isSectionActive("Начинки");
        assertTrue("Не активна вкладка 'Начинки'", homePage.isSectionActive("Начинки"));
    }
}
