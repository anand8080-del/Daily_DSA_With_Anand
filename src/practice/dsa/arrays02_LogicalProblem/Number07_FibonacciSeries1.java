package practice.dsa.arrays02_LogicalProblem;

public class Number07_FibonacciSeries1 {
	
	public static void main(String[] args) {
		
		int n=10;
		
		FibonacciSeries1(n);
				
	}
	
	public static void FibonacciSeries1(int n)
	{
		
        int first=0;
        
        int second=1;
        
        System.out.print(first+ " "+second+" ");
        
        int result;
        
        for(int i=0;i<n;i++)
        {
        	result=first+second;
        	
        	System.out.print(result+" ");
        	
        	first= second;
        	second = result;
        	
        }
	}

}
