package practice.dsa.arrays01_linearsearch;

public class LinearSearch05_FindTheFirstOccuranceOfString {
	
	public static void main(String[] args) {
		
		String name = "Anand";
		
		char [] chars = name.toCharArray();
		
		
		char FirstOccurance = 'n';	
		
		firstOccurance(name, chars , FirstOccurance);
		
	}
	
	public static void firstOccurance(String name, char[] chars, char FirstOccurance )
	{
		for(int i=0;i<chars.length;i++)
		{
			if(chars[i]==FirstOccurance)
			{
				System.out.println("First Occurance Find At of " + FirstOccurance +" Find At Index "+i);
				break;
			}
		}
	}
	


}
