package practice.dsa.arrays02_LogicalProblem;

public class Number05_PrimeNumber {
	
	public static void main(String[] args) {
		
		//the Number is Divisible by Own only This Numbers is Known as Prime Numbers
		
       int prime=1287;
       
       //For the Checking Prime Numbers Check Half Numbers of that Numbers are Divisible If Any one Divisible then Change the Flag
       
       boolean flag=true;
       
       
       for(int i =2;i<prime/2;i++)
       {
    	   if(prime%i==0)
    	   {
    		   flag=false;
    		   break;
    	   }
    	          }
       
       if(flag==true)
       {
    	   System.out.println("Number is Prime: "+prime);
       }
       else
       {
    	   System.out.println("Number is Not Prime: "+prime);
       }
    	   
       
       
       
       
       // find the Prime Numbers
       
       int numbra = 3;
       
       boolean flager = true;
      
       
       for(int i=2;i<numbra/2;i++)   // for the Checking The Number Is Prime Or Not Always Loop Start From The @ Because 1 Is Divisible For The Each and Every Number
       {
    	   if(numbra%i==0)
    	   {
    		   flager=false;
    		   break;
    	   }
    	   
       }
       
       if(flager==true)
       {
    	   System.out.println("The Number is a Prime Number: "+ numbra);
       }
       else
       {
    	   System.out.println("The Number is Not a Prime Number: "+numbra);
       }
	}

}






