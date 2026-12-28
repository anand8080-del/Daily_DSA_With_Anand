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
	  
	  
	  
	  
	
	  
	  
	  
	  
	  
	  
	  
	  
	  // For The Any Of the Number Use This Approch
	  
	  int numbra =1634;
	  
	  int temp1 = numbra;
	  
	  int temp2 = numbra;
	  
	  int counter=0;
	  
	  int sum=0;
	  
	  while(temp1>0)
	  {  
		counter++;
		temp1=temp1/10;    
	  }
	 
	  while(temp2>0)
	  {
		  int ssr = temp2%10;
		  
		  int power=1;
		  
		  for(int i=1;i<=counter;i++)
		  {
			  power = power*ssr;   //27
		  }
		  
		  sum=sum+power;
		  
		  temp2=temp2/10;
		  
	  }
	  
	   if(numbra==sum)
	   {
		   System.out.println("Number Is an Palindrome: "+sum);
	   }
	   else {
		   
		   System.out.println("Number Is Not a Palindrome: "+sum);
	   }
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   
	   // Find the ArmsStrong Number 
	   
	   int ana=153;
	   
	   int tempr1 = ana;
	   
	   int tempr2=ana;
	   
	   int count=0;
	   
	   
	   
	   while(tempr1>0)
	   {
		   count++;
		   tempr1=tempr1/10;
	   }
	   
	   int summer=0;
	   
	  while(tempr2>0)
	  {
		  int power=1;
		  
		  int ssr= tempr2%10;
		  
		  for(int i=1;i<=count;i++)
		  {
			  power=power*ssr;
		  }
		  
		  tempr2=tempr2/10;
		  summer=summer+power;
		  
		
	  }
	  
	if(ana==summer)
	{
		System.out.println("The Number is Palindrome: "+summer);
	}
	else
	{
		System.out.println("The Number is Not a Palindrome: "+summer);
	}
	
	}

}
