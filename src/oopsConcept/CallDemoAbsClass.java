package oopsConcept;

public class CallDemoAbsClass extends DemoAbsClass
{


	public void meth2() 
	{
		System.out.println("this is my password");
		
	}

	public static void main(String[] args)
	{
		CallDemoAbsClass cdc = new CallDemoAbsClass();
		cdc.meth1();
		cdc.meth2();
	}
	
}
