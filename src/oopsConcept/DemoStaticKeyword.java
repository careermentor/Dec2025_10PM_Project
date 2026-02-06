package oopsConcept;

public class DemoStaticKeyword 
{

	static int x = 100;
	static int y = 200;
	
	public static void meth1()
	{
		
		System.out.println(x);
	}
	
	public void meth2()
	{
		int x = 100;
		System.out.println(x);
	}
	
	public static void main(String[] args) 
	{
	
		meth1();
		
		DemoStaticKeyword ds = new DemoStaticKeyword();
				
		ds.meth2();
		
		System.out.println(y);
	}
	
}
