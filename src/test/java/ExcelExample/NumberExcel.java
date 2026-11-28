package ExcelExample;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class NumberExcel {

//	 @Test
//	 public void evenExcelData() throws IOException {
//		  FileInputStream fis=new FileInputStream("C:\Users\SAKSHI\Downloads\\NumbersExcel.xlsx");
//		  Workbook wb=WorkbookFactory.create(fis);
//		  Sheet sh=wb.getSheet("Sheet1");
//		  int rows = sh.getPhysicalNumberOfRows();
//		  int column = sh.getRow(0).getPhysicalNumberOfCells();
//		  String [][] str=new String[rows][column];
//		  for(int i=0;i<rows;i++) {
//			  for(int j=0;j<column;j++) {
//				  str[i][j]=sh.getRow(i).getCell(j).toString();
//			  }
//		  }
//		  for(int i=0;i<rows;i++) {
//			  for(int j=0;j<column;j++) {
//				  int num = (int) Double.parseDouble(str[i][j]);
//	                if (num % 2 == 0) {
//	                    System.out.println(num);
//			  }
//		  }
//		  
//	  
//	 }
//}
	 
	 @Test
	 public void primeExcelData() throws IOException {
		  FileInputStream fis=new FileInputStream("C:\\Users\\SAKSHI\\Downloads\\NumbersExcel.xlsx");
		  Workbook wb=WorkbookFactory.create(fis);
		  Sheet sh=wb.getSheet("Sheet1");
		  int rows = sh.getPhysicalNumberOfRows();
		  int column = sh.getRow(0).getPhysicalNumberOfCells();
		  String [][] str=new String[rows][column];
		  for(int i=0;i<rows;i++) {
			  for(int j=0;j<column;j++) {
				  str[i][j]=sh.getRow(i).getCell(j).toString();
			  }
		  }
		  for(int i=0;i<rows;i++) {
			  for(int j=0;j<column;j++) {
				  int num = (int) Double.parseDouble(str[i][j]);
				  int count = 0;

	                if (num > 1) {
	                    for (int k = 1; k <= num; k++) {
	                        if (num % k == 0) {
	                            count++;
	                        }
	                    }
	                    if (count == 2) {
	                        System.out.println(num);
	                    }
	                 }
		     }
		  
	  
	     }
     }
}
