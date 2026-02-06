package org.xyz.automation.saucedemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class DifferentControl 
{

	WebDriver driver;
	
	@BeforeMethod
	public void launchBrowser()
	{
				driver= new EdgeDriver();  //launch the edge browser
				
				driver.manage().window().maximize();
				
				driver.navigate().to("https://www.facebook.com/");
				
	}
	
	@AfterMethod
	public void closeBrowser()
	{
		driver.close();
		
	}
	
	@Test
	public void validate_login_func()
	{
		
		driver.findElement(By.id("email")).sendKeys("example@email.com");
		
		//driver.findElement(By.id("email")).clear();
		
		//driver.findElement(By.id("email")).sendKeys("user2@gmail.com");
		
		driver.findElement(By.id("pass")).sendKeys("pass1234");
		
		driver.findElement(By.name("login")).click();
		
			
	}
	
	@Test
	public void validate_signup_func()
	{
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		driver.findElement(By.name("firstname")).sendKeys("John");
		
		driver.findElement(By.name("lastname")).sendKeys("Seo");
		
		driver.findElement(By.xpath("//label[text()='Female']")).click();
	
		
	}
}
