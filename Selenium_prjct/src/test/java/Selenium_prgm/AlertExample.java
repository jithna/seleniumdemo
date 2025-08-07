package Selenium_prgm;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertExample {  // renamed class

    public static void main(String[] args) throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.get("http://demo.guru99.com/test/delete_customer.php");

        driver.findElement(By.name("cusid")).sendKeys("53920");
        driver.findElement(By.name("submit")).submit();

        Alert alert = driver.switchTo().alert();  // correct Alert usage
        String alertMessage = alert.getText();    // correct getText()
        System.out.println("Alert message: " + alertMessage);

        Thread.sleep(5000);

        alert.accept();  // accept the alert
    }
}
