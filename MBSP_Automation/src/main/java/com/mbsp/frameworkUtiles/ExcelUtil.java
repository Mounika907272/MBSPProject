package com.mbsp.frameworkUtiles;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
	static XSSFWorkbook workbook;
	static XSSFSheet sheet;
	static XSSFRow row;
	static XSSFCell cell;
	static FileInputStream fis;
	static int cloumnCount=0;
	public static HashMap<String, String> dictionary=new HashMap<String, String>();
	public ExcelUtil(String testcaseName) {
		try {
			fis=new FileInputStream(new File(Constants._test_Data_File));
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		try {
			workbook=new XSSFWorkbook(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		sheet=workbook.getSheet("TESTDATA");
		ArrayList<String> columnNames=getColumnNames();
		ArrayList<String> columnData=getCloumnData(testcaseName);
		dictionary.clear();
		for(int i=0;i<columnNames.size();i++) {
			dictionary.put(columnNames.get(i), columnData.get(i));
		}
		System.out.println(dictionary);
	}
	public  ArrayList<String> getColumnNames(){
		ArrayList<String> cloumnData=new ArrayList<String>();
		row=sheet.getRow(0);
		cloumnCount=row.getLastCellNum();
		for(int i=0;i<cloumnCount;i++) {
			cloumnData.add(row.getCell(i).getStringCellValue());
		}
		return cloumnData;

	}
	public static ArrayList<String> getCloumnData(String rowName){
		ArrayList<String> cloumnData=new ArrayList<String>();
		int rowCount=0;
		int rowNum=0;
		
		rowCount=sheet.getLastRowNum();
		for(int i=0;i<=rowCount;i++) {
			row=sheet.getRow(i);
			String rowValue=row.getCell(0).getStringCellValue();
			if(rowValue.trim().equalsIgnoreCase(rowName.trim())) {
				rowNum=i;
				break;
			}
		}
		   	row=sheet.getRow(rowNum);
			for(int i=0;i<cloumnCount;i++) {
				try {
				if(row.getCell(i).getStringCellValue().trim()==null) {
					
				}else if(row.getCell(i).getStringCellValue().trim().isEmpty()) {
					cloumnData.add("");
				} else cloumnData.add(row.getCell(i).getStringCellValue());
				}catch(Exception e) {
					cloumnData.add("");
				}
				
			}
		
		return cloumnData;

	}
	public static String getTestData(String columnName) {
		try {
			return dictionary.get(columnName.trim());
		}catch(Exception e) {
			return "";
		}
	}
}
