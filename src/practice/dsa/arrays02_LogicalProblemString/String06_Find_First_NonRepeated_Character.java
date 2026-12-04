package practice.dsa.arrays02_LogicalProblemString;

import java.util.Arrays;

public class String06_Find_First_NonRepeated_Character {
	
	public static void main(String[] args) {
		
		String req = "anandaa";
		
		First(req);
		
	}
	
	public static char First(String req)
	{
		char[] chr = req.toCharArray();
		
		boolean[] bool = new boolean[req.length()];
		
	    System.out.println(Arrays.toString(bool));
		
		for(int i=0;i<chr.length;i++)
		{
			if(bool[i] == true)
			{
				continue;
			}

			int counter=1;
			
			for(int j=i+1;j<chr.length;j++)
			{
				if(chr[i]==chr[j])
				{
                   counter++;
                   bool[j] = true;
                   
				}
			}	
				if(counter==1) {
					
					System.out.println("The Non Repeated char in First Order");
				}
				
				
				
				
				
		}
		
		return 0;
	}

}
