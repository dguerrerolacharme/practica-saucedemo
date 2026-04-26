package test;

import base.BaseTest;
import org.junit.Test;
import pages.LoginPage;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class LoginFallidoTest extends BaseTest {

    @Test
    public void loginFallido(){

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("locked_out_user", "secret_sauce");

        assertTrue("El mensaje de error no se muestra", loginPage.isErrorVisible());
        assertEquals("Epic sadface: Sorry, this user has been locked out.", loginPage.getErrorMessage());
    }

}
