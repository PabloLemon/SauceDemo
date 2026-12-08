package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegisterPage extends BasePage{

    @FindBy(xpath = "//input[@data-test='username']")
    private WebElement userNameInput;

    @FindBy(xpath = "//input[@data-test='password']")
    private WebElement passwordInput;

    @FindBy(xpath ="//input[@data-test='login-button']")
    private WebElement buttonLogin;

    @FindBy(xpath ="//h3[@data-test='error']")
    private WebElement errorMessageLocator;

    public RegisterPage(WebDriver driver){
        super(driver);
        PageFactory.initElements(driver,this);
    }

    public void registerName(String name) {
        waitDriver.until(ExpectedConditions.visibilityOf(userNameInput));
        userNameInput.sendKeys(name);
    }
    public void registerPassword(String password){
        passwordInput.sendKeys(password);
    }

    public void loginButton() {
        buttonLogin.click();
    }

    public String getErrorMessage() {
        return errorMessageLocator.getText();
    }
}
