package practice.dsa.arrays02_LogicalProblem;

public class Number08_FactorialNumber {
	
	public static void main(String[] args) {
		// The Factorial Of Numbers Logic EX: 4! = 1 × 2 × 3 × 4   Factorial:24
		
		long num=30;
		
		int result=1;
		
		System.out.println("The Factorial of the Number is: "+ FindFactorial(num, result));
		
	}
	
	public static int FindFactorial(long num, int result)
	{
		for(int i=1;i<=num;i++)
		{
			result*=i;
			
		}
		
		return result;
	}

}


