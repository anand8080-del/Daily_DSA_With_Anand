package practice.dsa.arrays02_LogicalProblemString;

import java.util.Arrays;

public class FindFreqCharacters {
	
	public static void main(String[] args) {
		
		
		String state = "maharashtra";
		
		char[] chr = state.toCharArray();
		
		boolean[] bool = new boolean[chr.length];
		
		System.out.println(Arrays.toString(bool));
		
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
			
			System.out.println("the Charecter is: "+chr[i] + " frequencyc is: "+counter);

			
		}
				
		
	}
}
