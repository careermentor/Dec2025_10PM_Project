package org.xyz.automation.saucedemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class WebElement_List 
{

	@Test
	public void validate_login_func() throws Exception
	{
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		driver.get("https://www.saucedemo.com/");
		
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		//driver.manage().timeouts().pageLoadTimeout(Duration.ofMinutes(10));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		
		WebElement username_element = driver.findElement(By.id("user-name"));
		
		username_element.sendKeys("standard_user");
		
		//driver.findElement(By.id("user-name")).sendKeys("standard_user");
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		
		driver.findElement(By.cssSelector("[type='submit']")).click();
		
		//Thread.sleep(2000);
		
		//driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).click();
		
		
		List<WebElement> list_product = driver.findElements(By.cssSelector("[class='inventory_item_name ']"));
		list_product.get(1).click();
		System.out.println(list_product.get(1).getText());
		/*
		for(WebElement list: list_product)
		{
			System.out.println(list.getText());
		}
		*/
	}
	
}
