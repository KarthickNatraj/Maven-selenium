package com.utility;

import java.io.File;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelData {
	public static void getParticularCellData() {
		try {
			File file = new File("C:\\Users\\Admin\\Downloads\\DataDriven_IPT.xlsx");
			Workbook book = new XSSFWorkbook(file);
			Sheet sheet = book.getSheet("Sheet1");
			int lastRowNum = sheet.getLastRowNum();
			System.out.println("No of rows "+lastRowNum);
			Row row = sheet.getRow(3);
			Cell cell = row.getCell(2);
			String data = cell.getStringCellValue();
			System.out.println(data);
			} catch (Exception e)
		     {
			e.getStackTrace();
		    }
		}
	public static void getAllData() {
		try {File file = new File("C:\\\\Users\\\\Admin\\\\Downloads\\\\DataDriven_IPT.xlsx");
		Workbook book = new XSSFWorkbook(file);
		Sheet sheet = book.getSheet("Sheet1");
		int lastRowNum = sheet.getLastRowNum();
		System.out.println("No of rows "+lastRowNum );
		short lastCellNum = sheet.getRow(0).getLastCellNum();
		System.out.println("No of columns "+lastCellNum);
		Row row;
		for (int i = 0; i <= lastRowNum; i++) {
			row = sheet.getRow(i);
		
		
		for (int j = 0; j<= lastCellNum; j++) {
			Cell cell = row.getCell(j);
			DataFormatter dataformatter = new DataFormatter();
			String data = dataformatter.formatCellValue(cell);
		
		System.out.println(data);}	
		
		} }
		catch (Exception e) {
			e.getStackTrace();
		}}
		public static String getCellYoutubeData(int rowvalue , int columnvalue) {
			    String data = null;
			try {
				File file = new File ("C:\\Users\\Admin\\Downloads\\DataDriven_IPT.xlsx");
				Workbook book = new XSSFWorkbook(file);
				Sheet sheet = book.getSheet("Sheet1");
				Row row = sheet.getRow(rowvalue);
				Cell cell = row.getCell(columnvalue);
				DataFormatter dataformatter = new DataFormatter();
				 data = dataformatter.formatCellValue(cell);
				
				} catch (Exception e) {
				e.getStackTrace();
			} 
			return data;
			
			}
	public static void main(String[] args) {
		//getParticularCellData();
		//getAllData();
	
		
	}
}
	
		