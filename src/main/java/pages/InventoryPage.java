package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {

    private WebDriver driver;

    private By inventoryList = By.className("inventory_list");

    public InventoryPage(WebDriver driver){
        this.driver = driver;
    }

    public boolean isInventoryVisible(){
        return driver.findElement(inventoryList).isDisplayed();
    }

}
