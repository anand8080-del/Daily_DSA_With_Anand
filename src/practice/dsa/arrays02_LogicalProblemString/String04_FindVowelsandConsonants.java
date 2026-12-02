package practice.dsa.arrays02_LogicalProblemString;

import java.util.Arrays;

public class String04_FindVowelsandConsonants {
	
	public static void main(String[] args) {
		
//		Vowels: A, E, I, O, U
//		Consonants: All other English alphabet letters (B, C, D, F, G, etc.).
		
		String namer="hello Word ";
		
		VowelsConsonants(namer);
		
	}
	
	public static void VowelsConsonants(String namer)
	{
		char[] chr = namer.toCharArray();
		
		String vowels="";
		
		String consonants="";
		
		for(int i=0;i<chr.length;i++)
		{
			if(chr[i]=='a'|| chr[i]=='e' || chr[i]=='i' || chr[i]=='o' || chr[i]=='u')
			{
				vowels+=chr[i];
			}
			else
			{
				consonants+=chr[i];
			}
		}
		
		String[] str1 = vowels.split("");
		
		String[] str2 = consonants.split("");
		
		System.out.println(Arrays.toString(str1));
		
		System.out.println(Arrays.toString(str2));
		
		
	}

}
