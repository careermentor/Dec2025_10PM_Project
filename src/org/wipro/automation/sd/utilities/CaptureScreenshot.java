package org.wipro.automation.sd.utilities;

import java.io.File;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class CaptureScreenshot 
{
	
	//ctrl+shift+o (import the package/class)

	public static void testresult(WebDriver driver, String name) throws Exception
	{
		
		TakesScreenshot ts = (TakesScreenshot) driver;  // take screenshot like Print Screen
		
		File f = ts.getScreenshotAs(OutputType.FILE);
		
		File fd = new File("./screenshot/functional/" + name + ".png");
		
		
		FileUtils.copyFile(f, fd);
		
		
	}
	
}
