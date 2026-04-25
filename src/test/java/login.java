import io.github.bonigarcia.wdm.WebDriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class login {
    //contantes centralizadas
    private static final String URL = "https://www.saucedemo.com/"; //URL a manejar
    private static final String USER = "standard_user";
    private static final String PASSWORD = "secret_sauce";

    public void main(){
        //declaracion del web driver
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        //Configuración inicial
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get(URL);

        WebElement userName = driver.findElement(By.name("user-name"));
        userName.sendKeys(USER);
        WebElement password = driver.findElement(By.name("password"));
        password.sendKeys(PASSWORD);
        driver.findElement(By.id("login-button")).click();

        driver.quit();

    }
}
