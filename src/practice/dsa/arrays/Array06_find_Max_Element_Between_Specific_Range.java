package practice.dsa.arrays;

import java.util.Arrays;

public class Array06_find_Max_Element_Between_Specific_Range {
	
	public static void main(String[] args) {
		
		// Find the Max element Between the range of 10 to 15 
		
		int [] arr = {12,32,3,2,32,432,4,21,421,241,4142,443,23,243,4321,3421,43214,34231,3143,31,54,7,858,68,8687,58};
		
		maxrange(arr,10,15);
		System.out.println("the maximum value is: ");
		System.out.println(Array06_find_Max_Element_Between_Specific_Range.maxrange(arr, 10, 15));
		
// Find The Maximum Number in Specific 
//		
//		int[] arrr = {543,5432,543,543,8765,765,43,543,654,56,43,456,43,3456,654,345,6543,2345,5434,57,765,67,6543,45,6543,456,654,456,543,34}; 
//		
//		int startRange=5;
//		int EndRange=10;
//		
//		int max=Integer.MIN_VALUE;
//		
//		for(int i=startRange;i<EndRange;i++)
//		{
//			if(arrr[i]>max)
//			{
//				max=arrr[i];
//			}
//		}
//	
//		System.out.println(max);
		
		
		
		
	}
	
	public static int maxrange(int []arr, int index1, int index2)
	{
		int max=Integer.MIN_VALUE;
		
		if(arr==null) 
		{
			return -1;           // this is the Edge Cases and also Known as Corner Cases that handles very imp 
		}
		
		if(index1>index2)
		{
			return -1;       // observe the code and modify the not handled Corner Cases
		}
		
		for(int i=index1;i<=index2;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
				
			}
		}
		
		return max;
	}

}
