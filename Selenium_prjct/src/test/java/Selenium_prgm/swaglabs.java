package Selenium_prgm;

import static org.testng.Assert.assertEquals;

import java.lang.classfile.instruction.NewMultiArrayInstruction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import dev.failsafe.internal.util.Assert;

public class swaglabs {
@Test
public void LoginButton() {
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/v1/");
	driver.findElement(By.name("user-name")).sendKeys("standard_user");
	driver.findElement(By.name("password")).sendKeys("secret_sauce");
	driver.findElement(By.id("login-button")).click();
	String logoText = driver.findElement(By.xpath("//div[@class='app_logo']")).getText();
    assertEquals(logoText, "SWAGLABS");
    
    driver.close();
}


	
}


