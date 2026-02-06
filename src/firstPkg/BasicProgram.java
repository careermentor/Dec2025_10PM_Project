package firstPkg;

public class BasicProgram 
{

	public boolean isEven(int num)
	{
		
		if(num%2 == 0)
		{
			return true;
		}
			
		else
			return false;
		
	}
	
	
	public static void main(String[] args) {
		
		BasicProgram bp = new BasicProgram();
		
		System.out.println(bp.isEven(5));
		System.out.println(bp.isEven(4));
		
	}
	
}
