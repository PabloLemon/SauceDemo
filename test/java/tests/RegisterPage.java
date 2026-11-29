package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BaseTest{

   // WebDriver driver;

    private final By userNameInput = By.xpath("//input[@data-test='username']");
    private final By passwordInput = By.xpath("//input[@data-test='password']");
    private final By buttonLogin = By.xpath("//input[@data-test='login-button']");

    public RegisterPage(WebDriver driver){
        this.driver=driver;
    }

    public void enterSauceDemo (String name,String password) {

        driver.findElement(userNameInput).sendKeys(name);
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickButton() {
        driver.findElement(buttonLogin).click();
    }
}
