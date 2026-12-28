package practice.dsa.arrays02_LogicalProblemString;

public class String01_ReverseString {
	
	public static void main(String[] args) {
		
		// Reverse a String
		
		String name="anand";  
		Revesre(name);   
	
		
		
	}
	
	public static void Revesre(String name)
	{
		
		char[] chr = name.toCharArray();
		
		for(int i=name.length()-1;i>=0;i--)  //index Start From 0 Because of this Need To >= and the length is 5 and we need 4 because 0 also count so name.length()-1
	     {
	    	 char ch=chr[i];
	    	 
	    	 System.out.print(ch);
	    	 
	     }
		
		
		
		
		// reverse the String 
		
		
		String namer = "anand";
		
		char[] chr1 = namer.toCharArray();
		
		for(int i=chr1.length-1;i>=0;i--)
		{
			System.out.print(chr1[i]);
		}
		
		
		
		
	}

}
