package Pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class pom3 {
	public static WebElement text_search(WebDriver driver) {

		WebElement element=driver.findElement(By.name("search_query"));
		return element;
		}

		public static WebElement serach_button(WebDriver driver) {
		//WebElement element=driver.findElement(By.id("search-icon-legacy"));
		WebElement element=driver.findElement(By.xpath("//*[@id=\"center\"]/yt-searchbox/button/span/span/div"));
		return element;
		}
		  public static WebElement search_card(WebDriver driver) {
		//WebElement element=driver.findElement(By.xpath("//div[@id='thumbnail-container']"));
		WebElement element=driver.findElement(By.xpath("//*[@id=\"video-title\"]/yt-formatted-string"));
		return element;
		}
		}