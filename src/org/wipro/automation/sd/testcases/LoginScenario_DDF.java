package org.wipro.automation.sd.testcases;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.automation.sd.base.InitiateBrowser;
import org.wipro.automation.sd.pages.LoginPage;
import org.wipro.automation.sd.pages.LoginPage_PF;
import org.wipro.automation.sd.testdata.DDF_TestData;

public class LoginScenario_DDF extends InitiateBrowser
{
	
	@Test(dataProvider="login",dataProviderClass=DDF_TestData.class)
	public void tc01_valid_credentail_login_page(String username, String password) throws Exception
	{
		
		LoginPage_PF login = new LoginPage_PF(driver);
		
		login.enter_username_textbox(username);
		login.enter_password_textbox(password);
		login.click_login_button();
		
		if(driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed())
		{
			System.out.println("login failed");
			
		}
		
		else
		{
			System.out.println("login successfully");
		}
		
	}

	
}
