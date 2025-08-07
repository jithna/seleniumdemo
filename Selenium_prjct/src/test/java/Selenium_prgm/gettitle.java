package Selenium_prgm;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class gettitle {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver();
		driver.get("http://demo.guru99.com/");
		String title = driver.getTitle();
		System.out.println("the title of the page is :"+ title);
		String currentUrl = driver.getCurrentUrl(); System.out.println("the URL of the page is :"+ currentUrl);
		String pageSource = driver.getPageSource();
		System.out.println("the source code of the page is :"+ pageSource);
		Thread.sleep(2000);
		driver.close();

	}

}
