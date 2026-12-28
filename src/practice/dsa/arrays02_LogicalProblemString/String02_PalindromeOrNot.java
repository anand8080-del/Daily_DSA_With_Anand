package practice.dsa.arrays02_LogicalProblemString;

public class String02_PalindromeOrNot {
	
	public static void main(String[] args) {
		
		String name="madam";
		
		String str =palindrome(name);
		
		System.out.println(str);		
		
	}
	
	public static String palindrome(String name)
	{
		
		char[] chr = name.toCharArray();
		
		String result="";
		
		for(int i=name.length()-1;i>=0;i--)
		{
			char che = name.charAt(i);
			
			result+=che;
		}
		
		if(name.equals(result))
		{
			System.out.print("String is Palindrome Result is: ");
			
			return result;
		}
		else 
		{
			System.out.print("String is Not Palindrome: ");
			return result;
		}
		
		
		
		
		
				
		
	}

}
