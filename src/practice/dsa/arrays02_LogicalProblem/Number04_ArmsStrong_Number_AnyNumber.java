package practice.dsa.arrays02_LogicalProblem;

public class Number04_ArmsStrong_Number_AnyNumber {
	
	public static void main(String[] args) {
		
		int num=1634;
		
		int Original = num;
		
	    int DigitsCount = 0;
	    
	    int temp=num;
	    
	    int sum=0;
	    
	    
	    //finding the Count of Digits 
	    
	    while(temp>0)
	    {
	      DigitsCount++;
	      temp=temp/10;	     
	    }
	    
	    
	    
	    while(num>0)
	    {
	    	int a1 = num%10;
	    	
	    	sum += Math.pow(a1, DigitsCount);
	    	
	    	num=num/10;
	    }
	    
	   if(sum==Original)
	   {
		   System.out.println("Armstrong Number Result is "+ sum);
	   }
	   else {
		   
		   System.out.println("this is not a Armstrong Number");
	   }
			
	    }
	
	
	
	
	
	
}


