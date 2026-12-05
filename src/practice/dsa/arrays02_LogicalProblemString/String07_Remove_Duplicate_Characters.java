package practice.dsa.arrays02_LogicalProblemString;

import java.util.Arrays;

public class String07_Remove_Duplicate_Characters {
	
	public static void main(String[] args) {
		
		String name= "anands";	
		removeDuplicate(name);
		
	}
	
	public static String removeDuplicate(String name)
	{
		char[] chr = name.toCharArray();
		
		boolean[] bool = new boolean[chr.length];
		
		System.out.print("Removed Duplicate Character is: ");
		
		for(int i=0;i<chr.length;i++)
		{
			if(bool[i]==true)
			{
				continue;
			}
			
			int counter=1;
			
			for(int j=i+1;j<chr.length;j++)
			{
				if(chr[i]==chr[j])
				{
					counter++;
					bool[j]=true;
				}
			}
			
			if(counter==1)
			{
				
			}
			else {
				
				System.out.print(chr[i]+", ");
			}
		}
		
		
		return "    ";
	}

}
