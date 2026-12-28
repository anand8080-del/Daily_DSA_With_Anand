package practice.dsa.arrays02_LogicalProblemString;

public class String09_Palindrome {
	
	public static void main(String[] args) {
		
		String name = "samar";
		
		String result = "";
		
		char[] as = name.toCharArray();
		
		for(int i=as.length-1;i>=0;i--)
		{
			char ss = as[i];
			
			result+=ss;
			
		}
		
		if(name.equals(result))
		{
			System.out.println("The Name is Palindrome: " + result);
		}
		else 
		{
			System.out.println("The Name is Not a Palindrome: "+result);
			
		}
		
	}

}
