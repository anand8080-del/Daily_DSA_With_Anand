package practice.dsa.arrays;
import java.util.*;
import java.lang.*;
import java.util.Arrays;

public class Array04_Find_the_Largest_Element {
	
	public static void main(String[] args) {
		
		//find the largest Elements in Array
		// same opposite logic for the find the lowest number in Array
		
		int [] arr = {13,21,214,412,1,2142,414,1242,-21,124,124,123,122};
		
		int num=Integer.MAX_VALUE;
		
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<num)
			{
				num=arr[i];
			}
		}
		
		System.out.println("The Highest number is: "+num);
		
		
		
		
		
		
		// find the highest Number in an Array
		
		int[] arr4 = {32,45,6,7,77,7,88,98,5,43,2,22,11};
		
		int max=0;
		
		for(int i=0;i<arr4.length;i++)
		{
			if(arr4[i]>max)
			{
				max=arr4[i];
			}
		}
		
		System.out.println(max);
	}

}
