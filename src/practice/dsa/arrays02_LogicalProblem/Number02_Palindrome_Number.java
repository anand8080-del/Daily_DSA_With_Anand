package practice.dsa.arrays02_LogicalProblem;

public class Number02_Palindrome_Number {
	
	public static void main(String[] args) {
	
		int num =122221;
		
		int reverse= 0;
		
		while(num>0)
		{
		    int a1 = num%10;
		    
		    reverse = reverse * 10 + a1;	
		    
		    num=num/10;
		}
		
		if(num==reverse)
		{
			System.out.println("Number is an Palindrome" + reverse);
		}
		else 
		{
			System.out.println("Number is Not a Palindrome "+reverse);
		}
	}

}
