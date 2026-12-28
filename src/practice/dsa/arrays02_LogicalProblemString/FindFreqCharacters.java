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
		
		
		System.out.println("----------------------------------------------------------------------------------------------------------------");
		
		// Find The Frequency of The Each Element 
		
		String freq = "samadhan";
		
	
		char[] chr1 = freq.toCharArray();
		
        boolean[] boolq = new boolean[chr1.length];	
        
        for(int i=0;i<chr1.length;i++)
        {
        	if(boolq[i]==true)
        	{
        		continue;
        	}
        	
        	int count=1;
        	for( int j=i+1;j<chr1.length;j++)
        	{
        		if(chr1[i]==chr1[j])
        		{
        			count++;
        			boolq[j]=true;
        		}
        	}
        	
        	System.out.println("The Character is:  "+chr1[i]+" And The Frequency Is a: "+count);
        }
        
        
        			
		
	}
}
