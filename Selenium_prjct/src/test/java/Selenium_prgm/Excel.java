package Selenium_prgm;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.util.concurrent.TimeUnit;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import dev.failsafe.internal.util.Assert;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Excel {

	 static void main(String[] args) throws Exception {

		        // Load the Excel file
		 FileInputStream file = new FileInputStream("C:\\Users\\hp\\Desktop\\sheet1.xls");

		        HSSFWorkbook wb1 = new HSSFWorkbook(file);
		        HSSFSheet sheet1 = wb1.getSheetAt(0);

		        WebDriverManager.chromedriver().setup();
		        WebDriver driver = new ChromeDriver();
		        driver.manage().window().maximize();
		        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		        driver.get("http://www.demo.guru99.com/v4");

		        // Iterate through each row in the Excel sheet
		        for (int i = 0; i <= sheet1.getLastRowNum(); i++) {
		            String username = sheet1.getRow(i).getCell(0).getStringCellValue();
		            String password = sheet1.getRow(i).getCell(1).getStringCellValue();
		            String expectedError = "User or Password is not valid";

		            // Enter credentials and submit
		            driver.findElement(By.xpath("html/body/form/table/tbody/tr[1]/td[2]/input")).sendKeys(username);
		            driver.findElement(By.xpath("html/body/form/table/tbody/tr[2]/td[2]/input")).sendKeys(password);
		            driver.findElement(By.xpath("html/body/form/table/tbody/tr[3]/td[2]/input[1]")).click();

		            // Handle alert and validate error
		            try {
		                Alert alert = driver.switchTo().alert();  // Switch to the alert
		                String actualText = alert.getText();
		                alert.accept();

		                if (actualText.equals(expectedError)) {
		                    System.out.println("Iteration " + i + ": " + sheet1.getRow(i).getCell(2).getStringCellValue());
		                } else {
		                    System.out.println("Unexpected error message.");
		                }

		            } catch (Exception e) {
		                // Check for successful login by page title
		                String actualTitle = driver.getTitle();
		                if (actualTitle.contains("hI")) {
		                    System.out.println("Test Passed");
		                } else {
		                    System.out.println("Test Failed");
		                }
		            }
		        }

		        // Close workbook and driver after completion
		        wb1.close();
		        driver.quit();
		    }
		}