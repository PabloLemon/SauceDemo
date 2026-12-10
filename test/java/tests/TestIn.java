package tests;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestIn extends BaseTest {

    @Test
    public void testUserRegistrationAndBuyProduct() {

        RegisterPage registerPage = new RegisterPage(driver);
        CheckOutRegister checkoutRegistration = new CheckOutRegister(driver);
        ProductsPage productsPage = new ProductsPage(driver);


        registerPage.registerName("standard_user");
        registerPage.registerPassword("secret_sauce");
        registerPage.loginButton();

        productsPage.Title();
        productsPage.addProduct();
        productsPage.iconCart();


        productsPage.buttonCheckOut();


        checkoutRegistration.registrationForm("Pablo", "Lennon", "12345");
        checkoutRegistration.continueButton();
        checkoutRegistration.buttonFinish();
    }

    @Test
    public void testLockedUserInSwagLabs() {
        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.registerName("locked_out_user");
        registerPage.registerPassword("secret_sauce");
        registerPage.loginButton();

       String expectedError = "Epic sadface: Sorry, this user has been locked out.";
       String actualError = registerPage.getErrorMessage();

       Assert.assertEquals(actualError,expectedError);
    }

    @Test
    public void testInSwagLabsWithInvalidData() {
        RegisterPage registerPage = new RegisterPage(driver);

        registerPage.registerName("standard_userrr");
        registerPage.registerPassword("secret_sauce");
        registerPage.loginButton();

        String expectedError = "Epic sadface: Username and password do not match any user in this service";
        String actualError = registerPage.getErrorMessage();

        Assert.assertEquals(expectedError,actualError);
    }
}

