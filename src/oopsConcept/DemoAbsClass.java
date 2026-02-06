package oopsConcept;

public abstract class DemoAbsClass 
{

	int a = 100;
	
	
	public void meth1()
	{
		a=200;
		System.out.println("this is concrete method");
	}
	
	public abstract void meth2();
	
	public static void main(String[] args) 
	{
		//DemoAbsClass dae = new DemoAbsClass();
		//dae.meth1();
		
		
	}
	
}
