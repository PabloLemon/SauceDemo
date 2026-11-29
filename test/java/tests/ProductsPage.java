package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;


public class ProductsPage{
    private final WebDriver driver;

    private final By pageTitle = By.className("title");
    private final By productAdd = By.xpath("//button[@data-test='add-to-cart-sauce-labs-bolt-t-shirt']");
    private final By cartIcon = By.xpath("//a[@class='shopping_cart_link']");
    private final By checkOut = By.xpath("//button[@class='btn btn_action btn_medium checkout_button ']");

    public ProductsPage (WebDriver driver){
        this.driver = driver;
    }

    public boolean isPageOpened() {
        return driver.findElement(pageTitle).isDisplayed();
    }

    public void AddToCart() {
        driver.findElement(productAdd).click();
    }

        public void iconCart() {
            driver.findElement(cartIcon).click();
    }

    public void buttonCheck() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkOut)).click();
    }
}
