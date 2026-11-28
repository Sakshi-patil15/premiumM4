package ExcelExample;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class Words {
	
//	@Test
//	public void palindrome() throws IOException {
//
//	    FileInputStream fis = new FileInputStream("C:\Users\SAKSHI\Downloads\\NumbersExcel.xlsx");
//	    Workbook wb = WorkbookFactory.create(fis);
//	    Sheet sh = wb.getSheet("Sheet3");
//	    int rows = sh.getPhysicalNumberOfRows();
//	    int column = sh.getRow(0).getPhysicalNumberOfCells();
//
//	    String[][] str = new String[rows][column];
//	    for (int i = 0; i < rows; i++) {
//	        for (int j = 0; j < column; j++) {
//	            str[i][j] = sh.getRow(i).getCell(j).toString();
//	        }
//	    }
//
//	    for (int i = 0; i < rows; i++) {
//	        for (int j = 0; j < column; j++) {
//	            String word = str[i][j];
//
//	            String rev = "";
//	            for (int k = word.length() - 1; k >= 0; k--) {
//	                rev = rev + word.charAt(k);
//	            }
//	            if (word.equalsIgnoreCase(rev)) {
//	                System.out.println(word + " = Palindrome");
//	            } else {
//	                System.out.println(word + " = Not Palindrome");
//	            }
//	        }
//	    }
//
//	    wb.close();
//	    fis.close();
//	}
	
//	@Test
//	public void reverse() throws IOException {
//
//	    FileInputStream fis = new FileInputStream("C:\Users\SAKSHI\Downloads\\NumbersExcel.xlsx");
//	    Workbook wb = WorkbookFactory.create(fis);
//	    Sheet sh = wb.getSheet("Sheet3");
//	    int rows = sh.getPhysicalNumberOfRows();
//	    int column = sh.getRow(0).getPhysicalNumberOfCells();
//
//	    String[][] str = new String[rows][column];
//	    for (int i = 0; i < rows; i++) {
//	        for (int j = 0; j < column; j++) {
//	            str[i][j] = sh.getRow(i).getCell(j).toString();
//	        }
//	    }
//
//	    for (int i = 0; i < rows; i++) {
//	        for (int j = 0; j < column; j++) {
//	            String word = str[i][j];
//
//	            String rev = "";
//	            for (int k = word.length() - 1; k >= 0; k--) {
//	            	 rev = rev + word.charAt(k);
//	            }
//	            System.out.println(rev);
//	            }
//	        
//	    }
//	   
//
//	    wb.close();
//	    fis.close();
//	}
	
	@Test
	public void duplicateLetterRemoval() throws IOException {

	    FileInputStream fis = new FileInputStream("C:\\Users\\SAKSHI\\Downloads\\NumbersExcel.xlsx");
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet3");
	    int rows = sh.getPhysicalNumberOfRows();
	    int column = sh.getRow(0).getPhysicalNumberOfCells();

	    String[][] str = new String[rows][column];
	    for (int i = 0; i < rows; i++) {
	        for (int j = 0; j < column; j++) {
	            str[i][j] = sh.getRow(i).getCell(j).toString();
	        }
	    }
	    for (int i = 0; i < rows; i++) {
	        for (int j = 0; j < column; j++) {
	            String word = str[i][j];
	            StringBuilder sb = new StringBuilder();
	            for (int k = 0; k < word.length(); k++) {
	                char ch = word.charAt(k);
	                if (sb.indexOf(String.valueOf(ch)) == -1) {
	                    sb.append(ch);
	                }
	            }
	            System.out.println(word + " = " + sb);
	        }
	    }
	    wb.close();
	    fis.close();
	}
}
