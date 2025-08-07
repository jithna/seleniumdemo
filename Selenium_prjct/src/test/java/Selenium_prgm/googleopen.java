package Selenium_prgm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class googleopen {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stubb
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
driver.get("https://www.saucedemo.com/v1/");
Thread.sleep(3000);
driver.close();
	}

}
