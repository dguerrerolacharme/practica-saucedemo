package test;

import static org.junit.Assert.assertTrue;
import base.BaseTest;
import org.junit.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void loginExitoso(){
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        loginPage.login("standard_user", "secret_sauce");

        assertTrue("El inventario no es visible",
                inventoryPage.isInventoryVisible());
    }
}

