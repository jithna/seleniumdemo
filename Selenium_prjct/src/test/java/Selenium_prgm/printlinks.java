package Selenium_prgm;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class printlinks {

	 private WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	        // Set the path to your ChromeDriver executable
	      
	        driver = new ChromeDriver();
	        driver.get("https://live.techpanda.org/");
	    }

	    @Test
	    public void printAllLinks() {
	        List<WebElement> links = driver.findElements(By.tagName("a"));
	        for (WebElement link : links) {
	            String href = link.getAttribute("href");
	            if (href != null && !href.isEmpty()) {
	                System.out.println(href);
	            }
	        }
	    }

	    @AfterClass
	    public void tearDown() {
	        if (driver != null) {
	            driver.quit();
	        }
	    }
	

	}


