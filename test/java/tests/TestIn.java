package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestIn extends BaseTest {

    @Test
     public void testUserRegistration() {
        RegisterPage registerPage = new RegisterPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        CheckoutRegistration checkoutRegistration = new CheckoutRegistration(driver);

        registerPage.enterSauceDemo("standard_user","secret_sauce");

        registerPage.clickButton();

        Assert.assertTrue(productsPage.isPageOpened(),"Не удалось войти на страницу товаров");

        productsPage.AddToCart();

        productsPage.iconCart();

        productsPage.buttonCheck();

        checkoutRegistration.RegistrationForm("Pablo","Lennon","20001");

        checkoutRegistration.ContinueButton();

        checkoutRegistration.buttonFinish();
    }
}
