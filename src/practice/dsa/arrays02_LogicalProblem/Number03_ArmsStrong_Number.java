package practice.dsa.arrays02_LogicalProblem;

public class Number03_ArmsStrong_Number {
	
	public static void main(String[] args) {
		
	
//	• 3 digits (1^3 + 5^3 + 3^3 = 153\)
//	• 4 digits (1^4 + 6^4 + 3^4 + 4^4 = 1634\)
//	• 5 digits (5^5 + 4^5 + 7^5 + 4^5 + 8^5 = 54748\)
	
	
	//for Three digits take raseTo 3 
	//for Four digits Take raseTo 4
	//its Depend Digits In an Number 
	
	int num = 153;
	
	int Original=num;
	
	int result=0;
	
	while(num>0)
	{
		int a1 = num%10;
		
		int resTo = a1*a1*a1;
		
		num=num/10;
		
		result=result+resTo;
			
	}
	
	
	  if(Original==result)
	  {
		  System.out.println("Number is ArmStrong Result is: "+ result);
	  }
	  else
	  {
		  System.out.println("Number is Not Armstrong Result is: "+result);
	  }
	
	
	}

}
