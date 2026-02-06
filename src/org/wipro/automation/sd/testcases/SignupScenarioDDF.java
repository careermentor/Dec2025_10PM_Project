package org.wipro.automation.sd.testcases;

import org.testng.annotations.Test;
import org.wipro.automation.sd.base.InitiateBrowser;
import org.wipro.automation.sd.pages.LoginPage;
import org.wipro.automation.sd.pages.SignupPage;
import org.wipro.automation.sd.testdata.DDF_TestData;

public class SignupScenarioDDF extends InitiateBrowser
{
	
	@Test(dataProvider="signup",dataProviderClass=DDF_TestData.class)
	public void tc02_valid_credentail_signup_page(String firstname, String lastname, String year, String username, String password) throws Exception
	{
		
		SignupPage signup = new SignupPage(driver);
		
		signup.click_Createnewaccount_button();
		
		
		
		signup.enter_firstame_textbox(firstname);
		signup.enter_lastame_textbox(lastname);
		signup.select_dob_day("14");
		signup.select_dob_month("Feb");
		signup.select_dob_year(year);
	
		signup.click_gender_female();
		signup.enter_username_textbox(username);
		signup.enter_password_textbox(password);
		//signup.click_signup_button();
		
		
	}
	
}
