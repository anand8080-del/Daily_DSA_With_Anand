package practice.dsa.arrays02_LogicalProblemString;

public class String08_StringAnagram {
	
	public static void main(String[] args) {
		
		// for the Finding Anagram we need to same character + same Count 
		
		String str1 = "listen";
		
		String str2 = "silent";
		
		for(int i=0;i<str1.length();i++)
		{
			char s1 = str1.charAt(i);
			
			
			for(int j=0;j<str2.length();j++)
			{
                 if(str2.charAt(i)==s1)
                 {
                	 System.out.println(str2.charAt(i));
                 }
			}
		}
		
		
		
		
		
		
	}

}
