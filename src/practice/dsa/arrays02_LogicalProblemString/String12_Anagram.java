package practice.dsa.arrays02_LogicalProblemString;

import java.util.*;
import java.util.Arrays;
import java.lang.*;


public class String12_Anagram
{
	public static void main(String[] args)
	{
		String name="race";
		
		int counter=0;
		
		char[] srr = name.toCharArray();
		
		boolean[] bell = new boolean[srr.length];
		
		String name2="care";
		
		char[] srr1 = name2.toCharArray();
		
		if(name.length()!=name2.length())
		{
			System.out.println("This Strings not a Palindrome");
		}
		
		for(int i=0;i<srr.length;i++)
		{
			if(bell[i]==true)
			{
				continue;
			}
			for(int j=0;j<srr1.length;j++)
			{
				if(srr[i]==srr1[j]&& !bell[j])
				{
					counter++;
					bell[j]=true;
					break;
				}
			}
		}
		
		if(counter==name.length())
		{
			System.out.println("This Strings are Anagram");
		}
		else {
			
			System.out.println("Tis Strings Not a Palindrome");
		}
	}
}