package Selenium_prgm;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class keyclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("http://demo.medlablive.in");

		driver.findElement(By.id("user_name")).sendKeys("demo");

		WebElement elementuser=driver.findElement(By.id("user_name"));

		elementuser.sendKeys(Keys.TAB);

		driver.findElement(By.id("password")).sendKeys("demo1212");

		WebElement elementPass=driver.findElement(By.id("password"));

		elementPass.sendKeys(Keys.TAB);

		WebElement elementClick=driver.findElement(By.name("Login"));

		elementClick.sendKeys(Keys.ENTER);
		Thread.sleep(3000);
		         driver.close();
		




	}

}
