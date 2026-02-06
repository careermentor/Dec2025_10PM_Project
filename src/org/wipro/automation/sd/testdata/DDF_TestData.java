package org.wipro.automation.sd.testdata;

import org.testng.annotations.DataProvider;

public class DDF_TestData 
{

	
	@DataProvider(name="login")
	public Object[][] login_data()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};   //1-D array
		
		Object[][] data3 = {{"standard_user","secret_sauce"},{"locked_out_user","secret_sauce"},{"problem_user","secret_sauce"}};   //1-D array
		return data3;
		
	}
	
	@DataProvider(name="signup")
	public Object[][] sign_data()
	{
		//String data1 = "user1";
		//Object[] data2 = {"user1","pass1"};   //1-D array
		
		Object[][] data3 = {{"John","Lee","2021","user1","pass1"},{"David","Leo","2022","user2","pass2"},{"Max","Dan","2020","user3","pass3"}};   //1-D array
		return data3;
		
	}
	
}
