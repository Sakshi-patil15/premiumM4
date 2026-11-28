package DDT;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.Test;

import com.crm.UtilityClass.FileUtility;

public class ReadFromFile {
	public static WebDriver driver=null;
	public static ChromeOptions options=null;	
	
//	 @Test
//	public static void fromProperties () throws IOException {
//		Properties prop=new Properties();
//		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\configure.properties");
//		prop.load(fis);
////		String browser=prop.getProperty("browser");	
////		String url=prop.getProperty("url");		
////		String username=prop.getProperty("username");
////		String password=prop.getProperty("password");	
//		String browser = FileUtility.fromProperties("browser");	
//		String url = FileUtility.fromProperties("url");		
//		String username = FileUtility.fromProperties("username");
//		String password = FileUtility.fromProperties("password");
//		
//		
//         options = new ChromeOptions();
//         options.addArguments("--incognito");
//         
//		 if(browser.equalsIgnoreCase("chrome")) {
//			  driver=new ChromeDriver();
//		  }else if(browser.equalsIgnoreCase("firefox")) {
//			  driver=new FirefoxDriver();
//		  }else if(browser.equalsIgnoreCase("edge")) {
//			  driver=new EdgeDriver();
//		  }else if(browser.equalsIgnoreCase("safari")) {
//			  driver=new SafariDriver();
//		  } else {
//			  driver=new ChromeDriver();
//		  }
//		    driver.manage().window().maximize();
//		    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
//		    driver.get(url);
//		  
//		    	driver.findElement(By.className("ico-login")).click();
//		    	driver.findElement(By.id("Email")).sendKeys(username);
//				driver.findElement(By.id("Password")).sendKeys(password);
//				driver.findElement(By.cssSelector(".button-1.login-button")).click();
//				System.out.println("I am Login");
//
//	}
//	 @Test
//	 public void singkeExcelData() throws EncryptedDocumentException, IOException {
//		 FileInputStream fis = new FileInputStream("C:\\Users\\SAKSHI\\OneDrive\\Documents\\dwslogin.xlsx");
//		 Workbook wb = WorkbookFactory.create(fis);
//		 Sheet sh = wb.getSheet("Sheet1");
//		 String email = sh.getRow(0).getCell(0).toString();
//		 System.out.println(email);
//	 }
//	 @Test
//	 public void multipleExcelData() throws EncryptedDocumentException, IOException {
//		 FileInputStream fis = new FileInputStream("C:\\Users\\SAKSHI\\OneDrive\\Documents\\dwslogin.xlsx");
//		 Workbook wb = WorkbookFactory.create(fis);
//		 Sheet sh = wb.getSheet("Sheet1");
//		String [] [] str = new String [2][2];
//		for (int i = 0; i < 2; i++) {
//			for (int j = 0; j < 2; j++) {
//				
//				str[i][j] = sh.getRow(i).getCell(j).toString();
//			}
//		}
////		read multiple data from str
//		for (int i = 0; i < 2; i++) {
//			for (int j = 0; j < 2; j++) {
//				System.out.println(str[i][j]);
//			}
//		}
//		System.out.println("========");
////	read single data from str
//		System.out.println(str[0][0]);
//		System.out.println(str[0][1]);
//		System.out.println(str[1][0]);
//		System.out.println(str[1][1]);
//	 }
	 
//	 @Test
//	 public void dynamicMultipleExcelData() throws EncryptedDocumentException, IOException {
//		 FileInputStream fis = new FileInputStream("C:\\Users\\SAKSHI\\OneDrive\\Documents\\dwslogin.xlsx");
//		 Workbook wb = WorkbookFactory.create(fis);
//		 Sheet sh = wb.getSheet("Sheet1");
//		 int row = sh.getPhysicalNumberOfRows();
//		 int column = sh.getPhysicalNumberOfRows();
//		 
//		 System.out.println("row size: "+row);
//		 System.out.println("column size: "+column);
//		 String [] [] str = new String [row][column];
//		for (int i = 0; i < row; i++) {
//			for (int j = 0; j < column; j++) {
//				str[i][j] = sh.getRow(i).getCell(j).toString();
//			}
//		}
////		read multiple data from str
//		for (int i = 0; i < row; i++) {
//			for (int j = 0; j < column; j++) {
//				System.out.println(str[i][j]);
//			}
//		}
//		System.out.println("========");
////	read single data from str
//		System.out.println(str[0][0]);
//		System.out.println(str[0][1]);
//		System.out.println(str[1][0]);
//		System.out.println(str[1][1]);
//	 }
	
	@Test
	 public static void single() throws EncryptedDocumentException, IOException{
		 System.out.println(FileUtility.singleDataFromExcel("Sheet1", 0, 0));
	 }
	@Test
	 public static void multiple() throws EncryptedDocumentException, IOException{
		 System.out.println(FileUtility.multipleDataFromExcel("Sheet1", 0));
	 }
}