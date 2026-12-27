package com.excelFactory;

import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelColumn {

	public static List<String> columnValue(String path,int columnNumber) throws Throwable {
		//location/path 
		
		
		//java
		FileInputStream fs= new FileInputStream(path);// 1st 
		
		//Apache POI
		XSSFWorkbook workbook=new XSSFWorkbook(fs);//1) workbook
		XSSFSheet sheet= workbook.getSheetAt(0);//2)worksheet
		List<String> myList= new ArrayList<String>();//List ==>ArrayList
		//Array = object ==> []
		//String = data type or Class
		int RowCount= sheet.getPhysicalNumberOfRows();//3)allrow ******
		
		//System.out.println("Total Rows Number::"+ RowCount); 
		for(int i=1;i<RowCount;i++) {//3)loop
			Row row=sheet.getRow(i);
			//System.out.println("Total Column Number::"+ row.getPhysicalNumberOfCells());
			if (row!=null) {
		int columnNo =row.getLastCellNum();
		for(int j=0;j<columnNo;j++) {	//4)all column & loop
			
			if(j==columnNumber) {
				Cell cell=row.getCell(j);//5)cell ==> data
				if(cell!=null) {				
					DataFormatter df= new DataFormatter();
					myList.add(df.formatCellValue(cell));
				}}}}}
		return myList;	
		
	}
	
	public static void main(String[] args) throws Throwable {
		String path = "./src/test/resources/Login Test data.xlsx";
		List<String> excelData =columnValue(path,1);
		System.out.println(excelData);
	}

}
