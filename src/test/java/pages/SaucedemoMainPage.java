package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

import java.util.List;

public class SaucedemoMainPage {

    WebDriver driver;

    public SaucedemoMainPage() {
        driver = Driver.getDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "react-burger-menu-btn")
    public WebElement hamburgerMenu;

    @FindBy(xpath = "//button[text()='Add to cart']")
    public List<WebElement> productsToAddToCart;

    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    public WebElement cartButton;

    public void addToCartFirstProduct(){
        if(productsToAddToCart.isEmpty()) throw new RuntimeException("No products to add to cart.");
        else productsToAddToCart.get(0).click();
    }

}