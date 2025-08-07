package testngprgms;

import static org.testng.Assert.assertEquals;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class swaglabs {
	@Test
	public void LoginButton() {
	{
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.findElement(By.name("user-name")).sendKeys("standard_user");
	driver.findElement(By.name("password")).sendKeys("secret_sauce");
	driver.findElement(By.id("login-button")).click();
	//Assert.assertEquals(driver.findElement(By.xpath("//div[@class='app_logo']")).getText(), "Swag Labs");
	 
	    String actualText = driver.findElement(By.xpath("//div[@class='app_logo']")).getText();
	  assertEquals(actualText,"Swag Labs");
	  driver.close();
	}



	}}