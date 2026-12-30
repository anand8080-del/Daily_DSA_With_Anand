package practice.dsa.arrays;

public class Array09_Sum_Avg_Array {

	public static void main(String[] args) {
		
		// calculate the sum and average of the elements inside the array
		
		int[] arr = {12,23,34,56,78,999,987};
		
		sum(arr);
		
		//Find The Average Of the Numbers Using Arrays Only 
		
//		int[] ars = {233,44,4,5,55,6,6,66,66,65,65,66,78,8,888,77};
//		
//		int divident = ars.length;
//		
//		int sum=0;
//		
//		for(int i=0;i<ars.length;i++)
//		{
//			sum+=ars[i];
//		}
//		
//		int result= sum/divident;
//		
//        System.out.println("The Sum Of The Elements is: "+sum);
//        System.out.println("The Average of the Elements is: "+result);
		
		
	}
	
	public static void sum(int [] arr)
	{
		int sum=0;     
		
		for(int i=0;i<arr.length;i++)
		{
			sum+=arr[i];
		}
		
		int avg= sum/arr.length;
		
		System.out.println("the total sum of the elements is: "+sum);
		
		System.out.println("the average of all Elements is: "+avg);
		
		
	}
}
