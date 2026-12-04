package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;

public class ProductsPage extends BasePage {

    @FindBy(className = "title")
    private WebElement pageTitle;

    @FindBy(xpath = "//button[@data-test='add-to-cart-sauce-labs-bolt-t-shirt']")
    private WebElement productAdd;

    @FindBy(xpath = "//a[@class='shopping_cart_link']")
    private WebElement cartIcon;
    @FindBy(xpath = "//div[@class='inventory_item_name']")

    private WebElement boltTshirt;

    @FindBy(xpath = "//button[@class='btn btn_action btn_medium checkout_button ']" )
    private WebElement checkOutButton;


    public ProductsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void Title() {waitDriver.until(ExpectedConditions.visibilityOf(pageTitle));}

    public void addProduct(){
        productAdd.click();
    }
    public void iconCart(){
        cartIcon.click();
        waitDriver.until(ExpectedConditions.visibilityOf(boltTshirt));
         String actualItemName = boltTshirt.getText();
         String expectedItemName = "Sauce Labs Bolt T-Shirt";
         Assert.assertEquals(actualItemName,expectedItemName,
                "Ошибка! В корзине не тот товар.Ожидали : " + expectedItemName + ", а нашли: "+ actualItemName);
    }
    public void buttonCheckOut() {
        checkOutButton.click();
    }
}