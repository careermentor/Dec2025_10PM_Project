package org.wipro.automation.sd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.wipro.automation.sd.utilities.ReadPropFiles;

public class SignupPage 
{

	WebDriver driver;
	
	public SignupPage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name="birthday_day")
	WebElement dob_day_element;
	
	public void click_Createnewaccount_button() throws Exception
	{
		driver.findElement(By.xpath(ReadPropFiles.read_element_data("login_createnewaccount_xpath"))).click();
	
	}
	
	public void enter_firstame_textbox(String fname) throws Exception
	{
		driver.findElement(By.name(ReadPropFiles.read_element_data("signup_firstname_name"))).sendKeys(fname);
		
	}
	
	public void enter_lastame_textbox(String lname) throws Exception
	{
		driver.findElement(By.name(ReadPropFiles.read_element_data("signup_lastname_name"))).sendKeys(lname);
		
	}
	
	public void select_dob_day(String day) throws Exception
	{
		Select dob_day = new Select(dob_day_element);
		
		dob_day.selectByVisibleText(day);
		
	}
	
	public void select_dob_month(String month) throws Exception
	{
		Select dob_month = new Select(driver.findElement(By.name(ReadPropFiles.read_element_data("signup_dob_month_name"))));
		
		dob_month.selectByVisibleText(month);
		
	}
	
	public void select_dob_year(String year) throws Exception
	{
		Select dob_year = new Select(driver.findElement(By.name(ReadPropFiles.read_element_data("signup_dob_year_name"))));
		
		dob_year.selectByVisibleText(year);
		
	}
	
	public void click_gender_female() throws Exception
	{
		driver.findElement(By.xpath(ReadPropFiles.read_element_data("signup_gender_female_xpath"))).click();
	
	}
	
	
	public void enter_username_textbox(String uname) throws Exception
	{
		driver.findElement(By.name(ReadPropFiles.read_element_data("signup_username_name"))).sendKeys(uname);
		
	}
	
	public void enter_password_textbox(String pass) throws Exception
	{
		driver.findElement(By.name(ReadPropFiles.read_element_data("signup_password_name"))).sendKeys(pass);
	
	}
	
	public void click_signup_button() throws Exception
	{
		driver.findElement(By.name(ReadPropFiles.read_element_data("signup_signupbttn_name"))).click();
	
	}
	
}
