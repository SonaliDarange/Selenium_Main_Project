package com.demowebshop.generic_utility;

	import java.io.FileInputStream;
	import java.io.FileNotFoundException;
	import java.io.IOException;
import java.util.Iterator;

import org.apache.poi.EncryptedDocumentException;
	import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
	import org.apache.poi.ss.usermodel.WorkbookFactory;

	public class ExcelUtility {
	  public Workbook wb;
	   
	   public final String filepathRegister= "./src/test/resources/TestScriptData/RegisterData.xlsx";
	   
	   //read data from cell
	   public String readDataFromSpecificCell(String filepath, String SheetName, int cellIndex, int rowIndex) throws EncryptedDocumentException, FileNotFoundException, IOException {
		   
		   wb =WorkbookFactory.create(new FileInputStream(filepath));
		   DataFormatter format = new DataFormatter();
		   return format.formatCellValue(wb.getSheet(SheetName).getRow(rowIndex).getCell(cellIndex));
		   
	   }
	   
	   public Object[][] getExcelDataFromSheet(String SheetName){
		   Object[][] data = null;
		   try( FileInputStream fis = new FileInputStream(filepathRegister);
				   Workbook wb= WorkbookFactory.create(fis);){
					Sheet   sh =wb.getSheet(SheetName);
					int rowCount = sh.getPhysicalNumberOfRows();
					int columnCount = sh.getRow(0).getPhysicalNumberOfCells();
					
					//Excluding the header row and serial number column
					data = new Object[rowCount-1][columnCount-1];
					DataFormatter format = new DataFormatter();
					
					for (int i = 1; i < rowCount; i++) {
						Row rh = sh.getRow(i);
						for(int j=1 ; j<columnCount ; j++) {
							data[i-1][j-1]=format.formatCellValue(rh.getCell(j));
						}
					}
			
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		   return data;
	   }
	}

	

