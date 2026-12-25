package practice.dsa.arrays02_LogicalProblem;

public class Number01_Reverse_Number {
	
	public static void main(String[] args) {
		
		//Reverse The Number
		int num=122387256;
		
	
		
		int reverse =0;
		
		while(num>0)
		{
			int a1 = num%10;   // %10 give You last Number Always    
			
			reverse = reverse*10+a1;      //0*10+6= 6 , 6*10+5 =65, 65*10+2=652  ...
			
			num=num/10;      // its Remove that Last number We Remove Last Number For Number will 0 After Reversing and While Loop Condition Will be False then Execution Stop
			
			
		}
		
		System.out.println(reverse);
		
		
		
		
		
		
	// reverse the Number 
		
		int pan = 2345678;
		
		int rev =0;
		
		while(pan>0)
		{
			int s1=pan%10;
			
			rev=rev*10+s1;
			
			pan=pan/10;
		}
		
		
		System.out.println(rev);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
	
	
}
