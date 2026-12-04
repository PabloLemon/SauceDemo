package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CheckOutRegister extends BasePage {

    @FindBy(xpath ="//input[@placeholder='First Name']" )
        private WebElement firstNameInput;

    @FindBy(xpath = "//input[@placeholder='Last Name']")
    private WebElement lastNameInput;

    @FindBy(xpath = "//input[@placeholder='Zip/Postal Code']")
    private WebElement postalCode;

    @FindBy(xpath = "//input[@data-test='continue']" )
    private WebElement buttonContinue;

    @FindBy(xpath = "//button[@class='btn btn_action btn_medium cart_button']" )
    private WebElement finishButton;

    public CheckOutRegister(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver,this);
    }
    public void registrationForm(String name,String lastName,String code) {
       waitDriver.until(ExpectedConditions.visibilityOf(firstNameInput));
        firstNameInput.sendKeys(name);
        lastNameInput.sendKeys(lastName);
        postalCode.sendKeys(code);
    }
    public void continueButton() {
         buttonContinue.click();
    }
    public void buttonFinish() {
        waitDriver.until(ExpectedConditions.elementToBeClickable(finishButton)).click();
    }
}
