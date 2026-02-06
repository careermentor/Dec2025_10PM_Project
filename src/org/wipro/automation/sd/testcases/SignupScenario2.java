package org.wipro.automation.sd.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.sd.base.InitiateBrowser;
import org.wipro.automation.sd.pages.LoginPage;
import org.wipro.automation.sd.pages.SignupPage;

public class SignupScenario2 extends InitiateBrowser
{
	
	@Test
	public void tc02_valid_credentail_signup_page() throws Exception
	{
		
		SignupPage signup = new SignupPage(driver);
		
		signup.click_Createnewaccount_button();
		
		
		
		signup.enter_firstame_textbox("John");
		signup.enter_lastame_textbox("Lee");
		signup.select_dob_day("14");
		signup.select_dob_month("Feb");
		signup.select_dob_year("2015");
	
		signup.click_gender_female();
		signup.enter_username_textbox("user4@gmail.com");
		signup.enter_password_textbox("vbjsvbjsvbsj");
		//signup.click_signup_button();
		
		
	}
	
}
