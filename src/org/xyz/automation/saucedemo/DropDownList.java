package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class DropDownList 
{

	@Test
	public void validate_login_func()
	{
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.facebook.com/");
		
	
		driver.findElement(By.xpath("//a[text()='Create neew account']")).click();
		
		Select day = new Select(driver.findElement(By.name("birthday_day")));
		day.selectByVisibleText("9");
		
		Select month = new Select(driver.findElement(By.name("birthday_month")));
		//month.selectByIndex(4);  //May
		//month.selectByValue("6"); //Jun
		month.selectByVisibleText("Dec"); 
		
		//month.deselectByVisibleText("Dec");
		
		//month.deselectAll();
	
	}
	
}
