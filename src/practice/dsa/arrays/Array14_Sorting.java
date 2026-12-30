package practice.dsa.arrays;

import java.util.Arrays;

public class Array14_Sorting {
	
	public static void main(String[] args) {
		
		int[] arr = {12,3,3,34,4324,532,32,235,34,6,4,64,4,643,6};
		
		sorting(arr);
		
		
		
//		int[] soll = {123,433,455,677,876,888,665,676,54444,3456,43233,455,66,777,3345,56};
//		
//		for(int i=0;i<soll.length;i++)
//		{
//			for(int j=i+1;j<soll.length;j++)
//			{
//				if(soll[i]>soll[j])
//				{
//					int temp = soll[i];
//					
//					soll[i]=soll[j];
//					
//					soll[j]=temp;
//				}
//			}
//		}
//		
//		System.out.println(Arrays.toString(soll));
		
	}
	
	public static void sorting(int[] arr )
	{
	     int i=0;
		
		for(int j=1;j<arr.length;j++)
		{
			if(arr[i] > arr[j])
			{
				int temp = arr[i];
				
				arr[i] = arr[j];
				
				arr[j] = temp;
			}
			
			i++;
		}
		
		System.out.println(Arrays.toString(arr));
	}
	

}
