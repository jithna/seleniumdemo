package testngprgms;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class loginmultipletest {
	WebDriver driver;

    @BeforeMethod
    public void setup() {
    WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");
    }

    @Test(invocationCount =10 )
    public void loginTest() throws InterruptedException {
        // Login credentials
        String username = "standard_user";
        String password = "secret_sauce";

        // Perform login
        driver.findElement(By.name("user-name")).sendKeys(username);
        driver.findElement(By.name("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        // Optionally, wait and verify login
      //  Thread.sleep(2000);  // Use WebDriverWait for better practice

     
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
