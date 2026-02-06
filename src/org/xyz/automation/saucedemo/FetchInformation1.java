package org.xyz.automation.saucedemo;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FetchInformation1 
{

	@Test
	public void isSeelctec_checkbox() throws Exception
	{
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		String exp_url = "https://mail.rediff.com/cgi-bin/login.cgi";
		
		driver.get(exp_url);
		
		System.out.println(driver.findElement(By.id("remember")).isSelected());
		
		driver.findElement(By.id("remember")).click();
		
		System.out.println(driver.findElement(By.id("remember")).isSelected());
		
		driver.findElement(By.className("signin-btn")).click();
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		
		wait.until(ExpectedConditions.alertIsPresent());
		
		driver.switchTo().alert().accept();
		
		
		wait.until(ExpectedConditions.textToBePresentInElement(driver.findElement(By.id("")), "Florida"));
		
		
		
	}
	
	@Test(enabled=false)
	public void validate_login_func() throws Exception
	{
		WebDriver driver = new EdgeDriver();  //launch the edge browser
		
		driver.manage().window().maximize();
		
		String exp_url = "https://www.facebook.com/";
		
		driver.get(exp_url);
		
		String act_url = driver.getCurrentUrl();
		
		Assert.assertEquals(act_url, exp_url);
		
	String exp_loginTitle = "Facebook – log in or sign up";
	
	String act_loginTitle = driver.getTitle();
	
	Assert.assertEquals(act_loginTitle, exp_loginTitle);
	
	String exp_username_text = "Email address or phone number";
	String act_username_text = driver.findElement(By.id("email")).getAttribute("placeholder");
	
	Assert.assertEquals(act_username_text, exp_username_text);
	
	Assert.assertEquals(driver.findElement(By.name("login")).getText(), "Log in");
	
	
		System.out.println(driver.findElement(By.name("login")).getLocation());
		
		//System.out.println(driver.getPageSource());
		
		
		System.out.println(driver.findElement(By.name("login")).isDisplayed());
		System.out.println(driver.findElement(By.name("login")).isEnabled());
		
		System.out.println("this is saucedemo output");
		
	}
	
}
