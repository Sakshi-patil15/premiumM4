package com.crm.UtilityClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
public static String fromProperties(String key) throws IOException {
	Properties prop=new Properties();
	FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\configure.properties");
	prop.load(fis);
	return prop.getProperty(key);
}
public static String singleDataFromExcel(String sheet,int row,int column) throws EncryptedDocumentException, IOException {
	FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\dwslogin.xlsx");
	 Workbook wb = WorkbookFactory.create(fis);
	 Sheet sh = wb.getSheet(sheet);
	 return sh.getRow(row).getCell(column).toString();
}

public static String[][] multipleDataFromExcel(String sheet , int physicalColumn) throws EncryptedDocumentException, IOException{
	FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\dwslogin.xlsx");
	 Workbook wb = WorkbookFactory.create(fis);
	 Sheet sh = wb.getSheet(sheet);
	 int row = sh.getPhysicalNumberOfRows();
	 int column = sh.getRow(physicalColumn).getPhysicalNumberOfCells();
	 System.out.println("row size: "+row);
	 System.out.println("column size: "+column);
	 String[][] str = new String[row][column];
	 for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				str[i][j] = sh.getRow(i).getCell(j).toString();
			}
		}
	 return str;
}
}
