package DDT;

import static org.testng.Assert.fail;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.EncryptedDocumentException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.UtilityClass.DwsBaseClass;
import com.crm.UtilityClass.SeleniumUtility;

public class SameButDifferent extends DwsBaseClass {
//	@DataProvider(name = "products")
//	public Object[][] sender(){
//		Object[][] obj = new Object[3][1];
//		obj[0][0] = "computer";
//		obj[1][0] = "laptop";
//		obj[2][0] = "mobile";
//		return obj;
//	}
//	
//	@DataProvider(name = "products")
//	public Object[][] sender() throws EncryptedDocumentException, IOException{
//		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\dwslogin.xlsx");
//		Workbook wb = WorkbookFactory.create(fis);
//		Sheet sh = wb.getSheet("Sheet2");
//		Object[][] obj = new Object[3][1];
//		obj[0][0] = sh.getRow(1).getCell(0).toString();
//		obj[1][0] = sh.getRow(2).getCell(0).toString();
//		obj[2][0] = sh.getRow(3).getCell(0).toString();
//		return obj;
//	}
	
	
//	@DataProvider(name = "logincred")
//	public Object[][] sender2(){
//		Object[][] obj = new Object[2][2];
//		obj[0][0] = "saakshipatil1504@gmail.com";
//		obj[0][1] = "sakshi@123";
//		obj[1][0] = "pra27@gmail.com";
//		obj[1][1] = "pra123";
//		return obj;
//	}
	
	@DataProvider(name = "logincred")
	public Object[][] sender2() throws EncryptedDocumentException, IOException{
		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\email.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet1");
		int row = sh.getPhysicalNumberOfRows();
		int column = sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row + " "+column);
		Object[][] obj = new Object[row-1][column];
		for (int i = 1; i < row; i++) {
			for (int j = 0; j < column; j++) {
				obj[i-1][j] = sh.getRow(i).getCell(j).toString();
			}
		}
		return obj;
	}
	
	
//@Test(dataProvider = "products")
//	public void singleData(String product) throws InterruptedException {
//		driver.findElement(By.id("small-searchterms")).sendKeys(product,Keys.ENTER);
//		Thread.sleep(2000);
//		List<WebElement> availableProduct = driver.findElements(By.cssSelector("div[class='product-item']"));
//		if (availableProduct.size()>0) {
//			Reporter.log(product+ "product is available",true);
//		}
//		else {
//			SeleniumUtility.screenshot(driver, "singleData");
//			fail(product+ " product is unavailable");
//		}
//	}
@Test(dataProvider = "logincred")
public void multipleCred(String username, String password) throws InterruptedException {
	String expected_url = "https://demowebshop.tricentis.com/";
	driver.findElement(By.className("ico-login")).click();
	driver.findElement(By.id("Email")).sendKeys(username);
	driver.findElement(By.id("Password")).sendKeys(password);
	driver.findElement(By.cssSelector(".button-1.login-button")).click();
	Thread.sleep(2000);
	String actual_url = driver.getCurrentUrl();
	if (actual_url.equals(expected_url)) {
		driver.findElement(By.className("ico-logout")).click();
		Reporter.log("login is successfull and no defect");
	}
	else {
		SeleniumUtility.screenshot(driver, "multiplecred");
		fail("login in not successfull");
	}
}
}
