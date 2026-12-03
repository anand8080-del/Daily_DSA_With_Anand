package practice.dsa.arrays02_LogicalProblemString;

public class String06_Find_First_NonRepeated_Character {
	
	public static void main(String[] args) {
		
		String req = "anandaa";
		
		First(req);
		
	}
	
	public static char First(String req)
	{
		char[] chr = req.toCharArray();
		
		boolean[] bool = new boolean[chr.length];
		
		for(int i=0;i<chr.length;i++)
		{
			if(bool[i] = true)
			{
				continue;
			}
			int counter=0;
			
			for(int j=i+1;j<chr.length;j++)
			{
				if(chr[i]==chr[j])
				{
                   counter++;
                   bool[j]=true;
                   System.out.println(chr[i]);
                   
				}
				else
				{
					counter++;
					System.out.println(chr[i]);
				}
						
			}
			
			if(counter==1)
			{
				System.out.println(chr[i]);
				break;
			}
			
			
		}
		
		return 0;
	}

}
