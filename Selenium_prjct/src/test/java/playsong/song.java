package playsong;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;

import Pom.pom3;

public class song {
	public static void playsong(WebDriver driver) {
		pom3.text_search(driver).sendKeys("SAJINI");
		//driver.manage().timeouts().implicitlyWait(50, TimeUnit.SECONDS);
		pom3.serach_button(driver).click();
		//driver.manage().timeouts().implicitlyWait(50, TimeUnit.SECONDS);
		pom3.search_card(driver).click();

		}

		}