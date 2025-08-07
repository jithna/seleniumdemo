package Selenium_prgm;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class multiplewindowhandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
			WebDriverManager.chromedriver().setup();
			WebDriver driver=new ChromeDriver();

			driver.get("http://omayo.blogspot.com/");
			driver.manage().window().maximize();
			 String parentWindowHandle = driver.getWindowHandle();
			       System.out.println("Parent window's handle -> " + parentWindowHandle);

			     
			       WebElement clickElement = driver.findElement(By.xpath("//a[text() ='Open a popup window']"));
			       clickElement.click();

			     
			Set<String> windowHandles = driver.getWindowHandles();
			// Get handles (IDs) of all open browser windows as a Set.

			Iterator<String> iterator = windowHandles.iterator();
			// Create an iterator to loop through the window handles.

			while (iterator.hasNext()) {
			// Loop through all available window handles.

			String childWindow = iterator.next();
			// Get the next window handle in the list.

			if (!parentWindowHandle.equals(childWindow)) {
			// Check if it's NOT the parent window → then it's a child window.

			driver.switchTo().window(childWindow);
			// Switch control from the parent to the child window.

			System.out.println("Child window title: " + driver.getTitle());
			// Print the title of the child window.

			driver.close();
			// Close the child window.
			}
			}

			driver.switchTo().window(parentWindowHandle);
			// After closing the child window, switch back to the parent window.
			}
			}

