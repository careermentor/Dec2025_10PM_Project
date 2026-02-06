package oopsConcept;

public class QA2 extends QA1
{
	
	final int x = 100;
	
	public void printValues()
	{
		//x=150;
		
		
		final int x = 200;
		//x=300;
		System.out.println(x); //200
		
		System.out.println(this.x); //100
		
		System.out.println(super.x); //500
		
		
		super.sum(20, 30);
		
	}
	
	public QA2()
	{
		System.out.println("this is QA2 constructor");
	}

	public void sub(int a, int b)
	{
		int c = a-b;
		System.out.println("sub of a&b: " + c);
	}
	
	public void sum(int a, int b)
	{
		int c = a*a+b*b;
		System.out.println("sum of a&b: " + c);
	}
	
	
	
	public static void main(String[] args) 
	{
	
		QA2 q2 = new QA2();
		q2.printValues();
		//q2.sub(20, 30);
		
		q2.sum(20, 30);
		
		
		//System.out.println(q2.x);
		
		//QA1 q1 = new QA1();
		//q1.sum(20, 30);
		//q2.qa1im();
	}

	
	public void qa1im() {
		System.out.println("this method is from QA1I interface");
	}
	
}
