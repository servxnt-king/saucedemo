package stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.InventoryPage;
import pages.LoginPage;
import utils.DriverFactory;

public class SauceSteps {

    WebDriver driver;
    LoginPage loginPage;
    InventoryPage inventoryPage;

    @Given("I navigate to SauceDemo website")
    public void navigateToSite() {
        driver = DriverFactory.getDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @When("I login with valid credentials")
    public void login() {
        loginPage = new LoginPage(driver);
        loginPage.login("standard_user", "secret_sauce");
    }

    @When("I select the highest priced item")
    public void selectHighestItem() {
        inventoryPage = new InventoryPage(driver);
    }

    @When("I add the item to the cart")
    public void addItemToCart() {
        inventoryPage.addHighestItemToCart();
        System.out.println(
                "Highest priced item selected: " +
                        inventoryPage.getHighestItemNameAndPrice()
        );
    }

    @Then("the cart item count should be {int}")
    public void verifyCartCount(int expectedCount) {
        int actualCount = inventoryPage.getCartItemCount();
        Assert.assertEquals(
                "Cart item count mismatch!",
                expectedCount,
                actualCount
        );
    }

    @After
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}