package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class FirstAutomation 
{

	@Test
	public void validate_login_func()
	{
		//WebDriver driver = new ChromeDriver();  //launch the chrome browser
		
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
		
		driver.navigate().to("https://www.facebook.com/");
		
		driver.navigate().back();
		
		driver.navigate().forward();
		
		driver.navigate().refresh();
		
		//driver.close(); //close only current window
		driver.quit();  //close all the windows
		
		
		//driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		//driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		//driver.findElement(By.cssSelector("[type='submit']")).click();
		
		// [type="submit"]
		
		//driver.close();
	}
	
}
