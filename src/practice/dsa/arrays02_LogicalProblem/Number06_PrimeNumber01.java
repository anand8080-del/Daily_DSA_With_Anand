package practice.dsa.arrays02_LogicalProblem;

public class Number06_PrimeNumber01 {
	
	public static void main(String[] args) {
		
		// For the Checking For Only Divisible by Own Check Numbers Up to The Half of that Number
		int num=2;
		
        boolean flag = true;
        
        if(num<=1)
        {
        	System.out.println("Enter the Valid Number: "+num);
        	
        }
        else
        {
          
        for(int i=2;i<num/2;i++)
        {
        	if(num%2==0)
        	{
        		flag=false;
        		break;
        	}
        }
        
        }
        
        if(flag==true)
        {
        	System.out.println("Number is Prime: "+num);
        }
        else
        {
        	System.out.println("Number is Not Prime: "+num);
        }
        
        
		
	}

}
