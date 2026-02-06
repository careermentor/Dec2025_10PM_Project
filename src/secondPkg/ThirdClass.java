package secondPkg;

import firstPkg.Calculator;
import firstPkg.FirstClass;

public class ThirdClass
{

	public static void main(String[] args) {
		
		FirstClass fc = new FirstClass();
		
		fc.meth2();  //500
		
		fc.printValues();
		
		System.out.println(fc.e);
		
		Calculator cal = new Calculator();
		cal.addition();
		cal.substraction();
		
		cal.sum(20, 30);
		cal.sum(50, 60);
		
		cal.sum(70, 80);
	}
	
}
