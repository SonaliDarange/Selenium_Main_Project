package com.Practice;

import java.io.File;
import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ReadDataFromExcel2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// To create Object of file
        File file = new File("C:\\Users\\PC\\Downloads\\Selenium_excelSheet.xlsx");
        // To ensure of the file is unavailable in the specified location
        //The exception properly handled
        
        try {
			Workbook wb = WorkbookFactory.create(new FileInputStream(file));
			Sheet sh = wb.getSheet("CustomerDetails");
			//String name = sh.getRow(2).getCell(1).getStringCellValue();
			//System.out.println(name);
			DataFormatter format = new DataFormatter();
			for (Row rw : sh) {
				for (Cell cl : rw) {
					
					
				}
			}
				
					
				
			
			
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}
        
        
	}

}
