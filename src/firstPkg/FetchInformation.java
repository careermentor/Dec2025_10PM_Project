package firstPkg;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class FetchInformation 
{
	
	public static void readpropfile() throws Exception 
	{
		
		FileReader fr = new FileReader("./DataFolder/data.properties");
		Properties prop = new Properties();
		
		prop.load(fr);
		System.out.println(prop.get("firstname"));
		System.out.println(prop.get("lastname"));
		
		System.out.println(prop.get("url"));
		
	}

	public static void readtextfile() throws Exception 
	{
		
		//File f = new File("C:\\TestData\\data.txt");  //file connection
		
		//File f = new File("./DataFolder/abc.txt"); 
		//FileReader fr = new FileReader(f);
		
		FileReader fr = new FileReader("./DataFolder/abc.txt");
		
		int r = fr.read();
		
		while(r!=-1)  //true
		{
			System.out.print((char)r);
			r = fr.read();
		}
		
	
		
	}
	
	
	public static void main(String[] args) throws Exception 
	{
	
		readpropfile();
		
		
		
	}
	
}
