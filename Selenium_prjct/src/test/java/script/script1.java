package script;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import Pom.pom1;
import io.github.bonigarcia.wdm.WebDriverManager;

public class script1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
	       
        WebDriver driver = new ChromeDriver();
       
        ChromeOptions options = new ChromeOptions();
       
        driver.get("https://www.google.com");
     
        pom1.web(driver).sendKeys("fruits");
     
        Thread.sleep(5000);
       
        pom1.web2(driver).click();
       
    }
}
