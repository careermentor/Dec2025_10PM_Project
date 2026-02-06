package oopsConcept;

public class QA4 extends QA2 implements QA3I
{

	public void div(int a, int b)
	{
		int c = a/b;
		System.out.println("div of a&b: " + c);
	}
	
	
	public static void main(String[] args) 
	{
	
		QA4 q4 = new QA4();
		q4.div(40, 20);
		//q4.mul(20, 30);
		q4.sub(20, 30);
		q4.sum(20, 30);
		
		//System.out.println(q4.x);
		
		//QA1 q1 = new QA1();
		//q1.sum(20, 30);
		/*
		DemoEncapsulation de = new DemoEncapsulation();
		System.out.println(de.getName());
		System.out.println(de.getAge());
		*/
		
		q4.qa3im();
	}


	
	public void qa3im() {
		System.out.println("this method is from QA3I interface");
	}
	
}
