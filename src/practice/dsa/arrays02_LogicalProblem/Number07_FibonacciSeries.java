package practice.dsa.arrays02_LogicalProblem;

public class Number07_FibonacciSeries {
	
	public static void main(String[] args) {
		
		//Find the Nth Fibonacci number.
		
		int n = 10;    
		
		Fibonacci(n);
	}
	
	public static void Fibonacci(int n)
	{
		int first=0;
		
		int second=1;
		
		int result=0;
		
		System.out.print(first+ " "+second+ " ");
		
		for(int i=0;i<n;i++)
		{
			result=first+second;
			
			System.out.print(result+ " ");
			
			first=second;
			
			second=result;
			
			
		}
		
		
		
		
		
		
	}

}
