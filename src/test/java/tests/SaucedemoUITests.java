package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utilities.ConfigReader;
import utilities.TestBase;

public class SaucedemoUITests extends TestBase {

    @Test(groups = {"smoke", "UI"})
    public void loginPositiveUITest() {
        // 1. Login to saucedemo
        SaucedemoLoginPage saucedemoLoginPage = new SaucedemoLoginPage();
        saucedemoLoginPage.saucedemoLogin(ConfigReader.getProperty("saucedemoUsername"), ConfigReader.getProperty("saucedemoPassword"));
        // 2. Validate that the main page is loaded by checking the visibility of the hamburger menu
        SaucedemoMainPage saucedemoMainPage = new SaucedemoMainPage();
        Assert.assertTrue(saucedemoMainPage.hamburgerMenu.isDisplayed(), "Hamburger menu is not displayed, or the main page hasn't loaded.");
    }

    @Test(groups = {"smoke", "UI"})
    public void loginNegativeUITest() {
        // 1. Login to saucedemo
        SaucedemoLoginPage saucedemoLoginPage = new SaucedemoLoginPage();
        saucedemoLoginPage.saucedemoLogin("sdLockedOutUser", "sdPassword");
        // 2. Validate that the error message is displayed and contains the expected text
        Assert.assertEquals(saucedemoLoginPage.errorMessage.getText(), "Epic sadface: Username and password do not match any user in this service");
    }

    @Test(groups = {"smoke", "UI"})
    public void endToEndPurchaseFlowUITest() {
        // 1. Login to saucedemo
        SaucedemoLoginPage saucedemoLoginPage = new SaucedemoLoginPage();
        saucedemoLoginPage.saucedemoLogin(ConfigReader.getProperty("saucedemoUsername"), ConfigReader.getProperty("saucedemoPassword"));
        // 2. Add first product to cart and proceed to checkout
        SaucedemoMainPage saucedemoMainPage = new SaucedemoMainPage();
        saucedemoMainPage.addToCartFirstProduct();
        saucedemoMainPage.cartButton.click();
        // 3. Fill in checkout info, finish checkout and validate the success message
        SaucedemoCartPage saucedemoCartPage=new SaucedemoCartPage();
        saucedemoCartPage.checkoutButton.click();
        SaucedemoCheckoutInfoPage saucedemoCheckoutInfoPage=new SaucedemoCheckoutInfoPage();
        saucedemoCheckoutInfoPage.submitInfo("John","Doe","60006");
        SaucedemoCheckoutOverviewPage saucedemoCheckoutOverviewPage=new SaucedemoCheckoutOverviewPage();
        saucedemoCheckoutOverviewPage.finishButton.click();
        SaucedemoCheckoutCompletePage saucedemoCheckoutCompletePage = new SaucedemoCheckoutCompletePage();
        // 4. Validate the success message
        String expectedSuccessMessage="Thank you for your order!";
        String actualSuccessMessage = saucedemoCheckoutCompletePage.successMessage.getText();
        Assert.assertEquals(actualSuccessMessage,expectedSuccessMessage);
    }
}
