package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutRegistration extends BaseTest {

    private final By firstNameInput = By.xpath("//input[@placeholder='First Name']");
    private final By lastNameInput = By.xpath("//input[@placeholder='Last Name']");
    private final By postalCode = By.xpath("//input[@placeholder='Zip/Postal Code']");
    private final By buttonContinue = By.xpath("//input[@data-test='continue']");
    private final By finishButton = By.xpath("//button[@class='btn btn_action btn_medium cart_button']");

    public  CheckoutRegistration(WebDriver driver){
        this.driver=driver;
    }
    public void RegistrationForm(String name,String lastName,String code){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));

        driver.findElement(firstNameInput).sendKeys(name);
        driver.findElement(lastNameInput).sendKeys(lastName);
        driver.findElement(postalCode).sendKeys(code);
    }

    public void ContinueButton(){
        driver.findElement(buttonContinue).click();
    }
    public void buttonFinish() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(finishButton)).click();
    }
}