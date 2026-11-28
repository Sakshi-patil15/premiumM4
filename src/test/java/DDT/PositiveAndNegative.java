package DDT;

import static org.testng.Assert.fail;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.crm.UtilityClass.DwsBaseClass;
import com.crm.UtilityClass.SeleniumUtility;

public class PositiveAndNegative extends DwsBaseClass{

	@DataProvider(name="loginCredential")
	public Object[][] sender2() throws EncryptedDocumentException, IOException{
		FileInputStream fis=new FileInputStream(".\\src\\test\\resources\\PositiveNegative.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Sheet1");
		int row=sh.getPhysicalNumberOfRows();
		int column=sh.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row+" "+column);
		Object [][]obj=new Object[row][column];
		for (int i = 1; i <row; i++) {
			for (int j = 0; j < column; j++) {
				obj[i-1][j]=sh.getRow(i).getCell(j).toString();
			}
		}
		return obj;
	}
	
	
	@Test(dataProvider="loginCredential")
	public void tc_001(String user,String pass,String validity) throws InterruptedException {
		String expected_url="";
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys(user);
		driver.findElement(By.id("Password")).sendKeys(pass);
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		Thread.sleep(2000);
		String actual_url=driver.getCurrentUrl();
		if(validity.equals("valid")) {
			if(actual_url.equals(expected_url)) {
				System.out.println("login is successfull with valid credentials and testcase pass");
				driver.findElement(By.className("ico-logout")).click();
			}
			else {
				SeleniumUtility.screenshot(driver, "tc_001 with"+validity);
				fail("login is unsuccessfull with valid credentials and testcase fail");
			}
		}
		else {
			if(actual_url!=expected_url)
				System.out.println("login is unsuccessfull with valid credentials and testcase pass");
			else {
				SeleniumUtility.screenshot(driver,"tc_001 with"+validity);
				System.out.println("login is successfull with valid credentials and testcase fail");
			}
		}
	}
}