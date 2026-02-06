package org.xyz.automation.saucedemo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class KeyboardMouseOperation 
{
	
	@Test
	public void handleFrames() throws Exception
	{
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://demoqa.com/frames");
		
		CaptureScreenshot.testresult(driver,"handleFrames_1");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='Frames']")).getText());
		
		driver.switchTo().frame("frame1");
		
		System.out.println(driver.findElement(By.xpath("//h1[text()='This is a sample page']")).getText());
		
		driver.switchTo().defaultContent();
		
		CaptureScreenshot.testresult(driver,"handleFrames_2");
	}
	
	@Test(enabled=true)
	public void handleAlerts() throws Exception
	{
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		
		driver.findElement(By.className("signin-btn")).click();
		
		Thread.sleep(5000);
		
		driver.switchTo().alert().accept();
		
		CaptureScreenshot.testresult(driver,"handleAlerts");
	}
	
	
	@Test(enabled=false)
	public void mousecontrol() throws Exception
	{
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.mphasis.com/home.html");
		
		//driver.findElement(By.xpath("//a[text()='Our Approach']")).click();
		
		//driver.findElement(By.id("email")).sendKeys("user1");
		
		Actions act = new Actions(driver);
		
		//act.click(driver.findElement(By.xpath("//a[text()='Our Approach']"))).perform();
		
		act.moveToElement(driver.findElement(By.xpath("//a[text()='Industries']")));
		
		//act.click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).perform();
		
		
		act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[text()=' HealthCare ']"))).keyUp(Keys.CONTROL).perform();
		
		act.click(driver.findElement(By.xpath("//a[text()='Careers']"))).perform();
		
		//act.keyDown(Keys.CONTROL).click(driver.findElement(By.xpath("//span[text()=' Life Sciences ']"))).keyUp(Keys.CONTROL).perform();
		/*
		Set<String> windowsid = driver.getWindowHandles();
		System.out.println(windowsid);
		
		Iterator<String> itr = windowsid.iterator();
		String win1 = itr.next();
		String win2 = itr.next();
		String win3 = itr.next();
		
		Thread.sleep(5000);
		
		driver.switchTo().window(win1);
		
		Thread.sleep(5000);
		
		driver.switchTo().window(win3);
		*/
		
		// 1. Get the IDs as a Set
		Set<String> windowsid = driver.getWindowHandles();
		
		Thread.sleep(5000);

		// 2. Convert Set to List so we can use indexes [0, 1, 2...]
		List<String> winList = new ArrayList<>(windowsid);

		// 3. Directly switch to whichever window you need
		driver.switchTo().window(winList.get(0)); // First window
		
		Thread.sleep(5000);
		//driver.switchTo().window(winList.get(1)); // Second window
		driver.switchTo().window(winList.get(2)); // Third window
		
	}

	@Test(enabled=false)
	public void keyboardcontrol() throws Exception
	{
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
		//driver.findElement(By.id("email")).sendKeys("user1");
		
		Actions act = new Actions(driver);
		
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		//act.sendKeys("user1").perform();
		
		//Thread.sleep(5000);
		
		//act.keyDown(Keys.CONTROL).sendKeys("a").keyUp(Keys.CONTROL).sendKeys(Keys.BACK_SPACE).perform();
		
		
		
		//act.sendKeys(Keys.TAB).perform();
		
		//act.sendKeys("pas1234").perform();
		
		//act.sendKeys(Keys.ENTER).perform();
		
		
	}
	
}
