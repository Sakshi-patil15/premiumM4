package ExcelExample;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class Sheet2 {
	
//	@Test
//	public void removeDuplicateDigits() throws IOException {
//
//	    FileInputStream fis = new FileInputStream("C:\Users\SAKSHI\Downloads\\NumbersExcel.xlsx");
//	    Workbook wb = WorkbookFactory.create(fis);
//	    Sheet sh = wb.getSheet("Sheet2");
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
//	    Set<String> set = new HashSet<>();
//	    for (int i = 0; i < rows; i++) {
//	        for (int j = 0; j < column; j++) {
//	            set.add(str[i][j]);
//	        }
//	    }
//
//	    for (String s : set) {
//	        System.out.println(s);
//	    }
//	    wb.close();
//	    fis.close();
//	}
//
//@Test
//public void removeConsecutive() throws IOException {
//
//    FileInputStream fis = new FileInputStream("C:\Users\SAKSHI\Downloads\\NumbersExcel.xlsx");
//    Workbook wb = WorkbookFactory.create(fis);
//    Sheet sh = wb.getSheet("Sheet2");
//    int rows = sh.getPhysicalNumberOfRows();
//    int column = sh.getRow(0).getPhysicalNumberOfCells();
//
//    String[][] str = new String[rows][column];
//    for (int i = 0; i < rows; i++) {
//        for (int j = 0; j < column; j++) {
//            str[i][j] = sh.getRow(i).getCell(j).toString();
//        }
//    }
//
//    for (int i = 0; i < rows; i++) {
//        for (int j = 0; j < column; j++) {
//
//            String num = str[i][j];
//            StringBuilder sb = new StringBuilder();
//            for (int k = 0; k < num.length(); k++) {
//                char ch = num.charAt(k);
//                if (sb.indexOf(String.valueOf(ch)) == -1) {
//                    sb.append(ch);
//                }
//            }
//            System.out.println(sb);
//        }
//    }
//
//    wb.close();
//    fis.close();
//}

	@Test
	public void removeDuplicateDigits() throws IOException {

	    FileInputStream fis = new FileInputStream("C:\\Users\\SAKSHI\\Downloads\\NumbersExcel.xlsx");
	    Workbook wb = WorkbookFactory.create(fis);
	    Sheet sh = wb.getSheet("Sheet2");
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
	            String num = str[i][j];
	            int sum = 0;
	            for (int k = 0; k < num.length(); k++) {
	                char ch = num.charAt(k);
	                sum = sum + Character.getNumericValue(ch);
	            }
	            System.out.println(num + " = " + sum);
	        }
	    }
	}
}
