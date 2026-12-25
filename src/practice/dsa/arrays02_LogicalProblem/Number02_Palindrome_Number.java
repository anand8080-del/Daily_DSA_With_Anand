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
		
		
		
		
		
		
		
		
		
		
		int numb = 121;
		
		int original = numb;
				
		int rev=0;
		
		while(numb>0)
		{
			int s1= numb%10;   //1
			
			rev = rev * 10 + s1;    //0*10+1 = 1 , 1*10+2 = 12, 12*10+1 = 121
			
			numb=numb/10;	
			
			
		}
		
		
		if(numb==rev)
		{
			System.out.println("The Number is Palindrome: "+ rev);
		}
		else {
			
			System.out.println("The Number Is Not a Palindrome: "+ rev);
		}
		
	}

}
