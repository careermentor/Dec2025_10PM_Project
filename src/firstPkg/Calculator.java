package firstPkg;

 public class Calculator 
{
	 String Title;
	 String Author;
	 
	 int a =20;
	 
	 public Calculator()
	 {
		 a = 20;
		int b = 30;
		int c = a+b;
		System.out.println("addition of a&b using constructor: " + c);  
		
	 }
	 
	 public Calculator(int a, int b)  //with arguments/parameters
	{
		int c = a+b;
		System.out.println("sum of a&b using constructor: " + c);
		
		
	}
	 

	 public int sum(int a, int b)  //with arguments/parameters
	{
		int c = a+b;
		System.out.println("sum of a&b: " + c);
		return c;
	}
	 
	 //30,40,50
	 //int x = 30+40
	 //x+50
	
	public int addition()  //without arguments/parameters
	{
		
		int a = 30;
		int b = 30;
		int c = a+b;
		System.out.println("addition of a&b: " + c);  //50
		
		String d = "java";
		
		return c;
		
		/*
		System.out.println(c);  //50
		
		System.out.println(a+b);  //50
		
		System.out.println("a");  //a
		
		System.out.println("a" + b);  //a30
		
		System.out.println("a" + "b");  //ab
		*/
	}
	
	public void substraction()
	{
		int a = 40;
		int b = 40;
		int c = a-b;
		System.out.println("difference between a&b:" + c);  //20
	}
	
	public static void main(String[] args) 
	{
	
		Calculator cal1 = new Calculator();
		Calculator cal2 = new Calculator(40, 50);
		
		cal2.addition();
		cal2.sum(30, 40);
		
		/*
		int x = cal.addition();  //
		
		System.out.println(x);
		
		cal.substraction();
		
		int y = cal.sum(30, 40);
		cal.sum(y, 50);
		*/
		//cal.sum(50, 60);
		
		//cal.sum(70, 80);
		///
		 
		
	}
	
}
