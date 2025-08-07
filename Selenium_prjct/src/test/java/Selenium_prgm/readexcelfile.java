package Selenium_prgm;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readexcelfile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		FileInputStream file = new FileInputStream(new File("C:\\Users\\hp\\Desktop\\readdata.xlsx"));
	       
	       // Create a workbook instance
	       XSSFWorkbook workbook = new XSSFWorkbook(file);
	       
	       // Get the first sheet from the workbook
	       XSSFSheet sheet = workbook.getSheetAt(0);
	       
	       // Iterate through each row in the sheet starting from row 1 (index 1, as index 0 is for headers)
	       for (int i = 1; i <= sheet.getLastRowNum(); i++) {
	           // Get the username, password, and message from each row
	           String username = sheet.getRow(i).getCell(0).getStringCellValue();
	           String password = sheet.getRow(i).getCell(1).getStringCellValue();
	           String message = sheet.getRow(i).getCell(2).getStringCellValue();
	           
	           // Print out the data in the desired format
	           System.out.println("Username: " + username);
	           System.out.println("Password: " + password);
	           System.out.println("Message: " + message);
	           //System.out.println();
	       }
	       
	       // Close the workbook
	       workbook.close();
	       
	       // Close the file input stream
	       file.close();
	   }



	}