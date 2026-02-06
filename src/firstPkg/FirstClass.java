package firstPkg;

 public class FirstClass 
{

	//global variable
	final int a = 100;
	float b = 10.5f;
	char c = 'X';
	boolean d  =true;
	
	public String e = "Java";
	
	 public void printValues()
	{
	//	a = 500;
		
		final int a = 200;  //local variable
		//a=300;
		System.out.println(a);  //300
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		
	}
	
	
	
	 public void meth2()
	{
		System.out.println(a);  //500
		System.out.println(e);
	}
	
	public static void main(String[] args)
	{
		
		FirstClass fc = new FirstClass();
		
		fc.meth2();  //500
		
		fc.printValues();
		
		System.out.println(fc.e);
		
		//SecondClass sc = new SecondClass();
		//sc.main(args);
		
		
	}
}
