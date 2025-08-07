package Selenium_prgm;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class linkclick {

	 private WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	       
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://live.techpanda.org/");
	    }

	    @Test
	    public void printAndClickAllLinks() throws InterruptedException {
	        // Find all links
	        List<WebElement> links = driver.findElements(By.tagName("a"));
	       
	        System.out.println("Total Links Found: " + links.size());

	        // Store links in an array to avoid StaleElementReferenceExceptio n
	        String[] linkTexts = new String[links.size()];
	        String[] linkHrefs = new String[links.size()];

	        for (int i = 0; i < links.size(); i++) {
	            linkTexts[i] = links.get(i).getText();
	            linkHrefs[i] = links.get(i).getAttribute("href");
	        }

	        // Click each link, one by one
	        for (int i = 0; i < linkHrefs.length; i++) {
	            if (linkHrefs[i] != null && !linkHrefs[i].isEmpty()) {
	                System.out.println("Clicking on: " + linkTexts[i] + " -> " + linkHrefs[i]);

	                try {
	                    driver.navigate().to(linkHrefs[i]);
	                    Thread.sleep(2000); // Wait for page to load
	                    System.out.println("Page Title: " + driver.getTitle());

	                    // Navigate back to the main page
	                    driver.navigate().back();
	                    Thread.sleep(2000); // Allow page to reload

	                } catch (Exception e) {
	                    System.out.println("Failed to click on: " + linkTexts[i] + " - " + e.getMessage());
	                }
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

