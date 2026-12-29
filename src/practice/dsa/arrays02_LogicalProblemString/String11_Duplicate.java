package practice.dsa.arrays02_LogicalProblemString;

public class String11_Duplicate {
	
	public static void main(String[] args) {
		
		String name= "aanand";
		
		char[] chr = name.toCharArray();
		
		System.out.print("The Duplicate Characters is: ");
		
		boolean[] som = new boolean[chr.length];
		
		for(int i=0;i<chr.length;i++)
		{
			if(som[i]==true)
			{
				continue;
			}
			int counter = 1;
			for(int j=i+1;j<chr.length;j++)
			{
				if(chr[i]==chr[j])
				{
					counter++;
					som[j]=true;
				}
			}
			
			if(counter>1)
			{
				System.out.print(chr[i]+",");
			}
		}
	}

}
