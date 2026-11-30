package practice.dsa.arrays02_LogicalProblem;

public class Number09_CheckNumberStrong {
	
	public static void main(String[] args) {
		
		int num=145;
		
		int original=num;
		
		int result=1;
		
		while(num>0)
		{
			int a1=num%10;
			
			result=result*a1;
		
			num=num/10;		
			
		}
		
		 if(original<=result)
		 {
			 System.out.println("The Number Is a Strong Number: "+result);
		 }
		 
		 else {
			 
			 System.out.println("The Number is Not a Strong Number: "+result);
		 }
		
	}

}



