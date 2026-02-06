package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class CalendarDemo 
{

	@Test(enabled=false)
	public void text_calendar()
	{
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://practice-automation.com/calendars/");
		
		driver.findElement(By.xpath("//input[contains(@name,'selectorenteradate')]")).sendKeys("2020-05-09");
		
		driver.findElement(By.xpath("//button[text()='9']")).click();
		
	}
		@Test
		public void icon_calendar() throws Exception
		{
			//WebDriver driver = new ChromeDriver();  //launch the chrome browser
			
			WebDriver driver = new EdgeDriver();  //launch the edge browser
			
			driver.manage().window().maximize();
			
			driver.get("https://www.agoda.com/");
			
			driver.findElement(By.cssSelector("[data-selenium='checkInBox']")).click();
			
			Thread.sleep(2000);
			
			driver.findElement(By.cssSelector("[data-selenium-date='2026-02-14']")).click();
			driver.findElement(By.cssSelector("[data-selenium-date='2026-02-15']")).click();
			
		
		}
}
