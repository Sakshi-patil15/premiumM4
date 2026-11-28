package com.crm.UtilityClass;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class SeleniumUtility {

    public static void pressKey(WebDriver driver,int count,Keys key) {		
    	Actions act=new Actions(driver);
    	for(int i=0;i<count;i++) {
    		act.keyDown(key).perform();
    		try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				
			}
    	}

	}    
    public static void screenshot(WebDriver driver,String name) {
    	String dynName = Utility.dynDateandTime(name);
    	TakesScreenshot ts=(TakesScreenshot)driver;
    	File screenshot = ts.getScreenshotAs(OutputType.FILE);
		File location=new File(".\\src\\main\\resources"+dynName+".png");
		try {
			FileHandler.copy(screenshot, location);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    }
    
   
    

}
