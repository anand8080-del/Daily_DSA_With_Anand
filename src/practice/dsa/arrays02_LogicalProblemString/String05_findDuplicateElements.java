package practice.dsa.arrays02_LogicalProblemString;

public class String05_findDuplicateElements {
	
	public static void main(String[] args) {
		
		String game="battleGroundMobileIndia";
		
		char[] chr = game.toCharArray();
		
		System.out.println("Repeated Characters is: ");
		
		for(int i=0;i<chr.length;i++)
		{
			for(int j=i+1;j<chr.length;j++)
			{
				if(chr[i]==chr[j])
				{
					System.out.print(chr[j]+" ");
				}
			}
		}
		
		
		//Find The Duplicate Numbers In an String 
		//using two pointers
		
//		String samer = "samadhan";
//		
//		char[] ttr = samer.toCharArray();
//		
//		for(int i=0;i<ttr.length;i++)
//		{
//			for(int j=i+1;j<ttr.length;j++)
//			{
//				if(ttr[i]==ttr[j])
//				{
//					System.out.print("Repeated Characters Is: "+ttr[i]);
//				}
//			}
//		}
		
	}

}
