package tests;
import org.testng.annotations.Test;

public class TestIn extends BaseTest {

    @Test
    public void testUserRegistration() {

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
}
