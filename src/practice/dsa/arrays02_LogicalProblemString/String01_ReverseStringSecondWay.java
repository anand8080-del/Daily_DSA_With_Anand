package practice.dsa.arrays02_LogicalProblemString;

public class String01_ReverseStringSecondWay {
	
	public static void main(String[] args) {
		
		String name="Anand";
		
		String reverse ="";
		
		for(int i=name.length()-1;i>=0;i--)
		{
			
			char chr = name.charAt(i);
			
			reverse+=chr;
		}
		
		System.out.println(reverse);
	}

}
