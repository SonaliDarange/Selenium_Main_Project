package com.Practice;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromexcel {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		// Object of file
		File file = new File("C:\\Users\\PC\\Downloads\\Selenium_excelSheet.xlsx");
		
		// Create object of FileinputStream
		FileInputStream fis = new FileInputStream(file);
		// To open the workbook by the compiler
		Workbook wb = WorkbookFactory.create(fis);
		//Open Sheet
		Sheet sh = wb.getSheet("CustomerDetails");
		//Access a Row
		Row rh = sh.getRow(1);
		//Access a cell
		Cell cellvalue = rh.getCell(1);
		
		// contact
		//Cell cellvalue2 = rh.getCell(2);
		
		//Address
		//Cell cellvalue3 = rh.getCell(3);
		//Fetch the value of the cell as String
		String customername = cellvalue.getStringCellValue();
		
		//double contact = cellvalue2.getNumericCellValue();
		
		//String address = cellvalue3.getStringCellValue();
		System.out.println("Customer Name : "+customername);
		//System.out.println("Contact : "+contact);
		//System.out.println("Address :"+address);
		//to close a opened workbook
		wb.close();
		
		
		
		
		

	}

}
