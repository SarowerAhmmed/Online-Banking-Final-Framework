package com.excelFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelTesting {
	
	
		public List<String> getExcelColumnValue(int colNo) throws Exception {
		String path = "./src/test/resources/Login Test data.xlsx";
		
		FileInputStream fs = new FileInputStream(path);
		
		XSSFWorkbook wb = new XSSFWorkbook(fs);
		XSSFSheet sheet = wb.getSheetAt(0);
		
		int rowNumberCount = sheet.getPhysicalNumberOfRows();
		List<String> myList = new ArrayList<>();
		
		for(int i=1;i<rowNumberCount;i++) {//1= no need header
			Row row =sheet.getRow(i);
		
		
			int columnCount =row.getLastCellNum();
			for(int j=0;j<columnCount;j++) {
				
				if(j== colNo) {// column filter
				
				Cell cell=row.getCell(j);
				if(cell !=null) {
				DataFormatter df= new DataFormatter();
				
				myList.add(df.formatCellValue(cell));
				}
				}
				
			}//2nd loop end
			
			
		}//1st loop end
		
			return 	myList;
	}
		
		public static void main(String[] args) throws Exception {
			ExcelTesting obj = new ExcelTesting();
			System.out.println("User = "+obj.getExcelColumnValue(0));
			System.out.println("Password = "+obj.getExcelColumnValue(1));
			System.out.println("URL= "+obj.getExcelColumnValue(2));
			
		}

}
