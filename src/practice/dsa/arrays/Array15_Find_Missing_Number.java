package practice.dsa.arrays;

import java.util.Arrays;

public class Array15_Find_Missing_Number {
	
	public static void main(String[] args) {
		
		//Find the missing number in Array
		// one more logic for this code with the help of XOR Operator 
		
		int[] arr = {1,2,3,4,5,6,7,9};    // get sum of all the elements   that is actual value 
		
		findMissing(arr);	
		
		
		int sum=0;
		
		int expectedResult = 0;
		
		int[] ars = {1,2,3,4,5,6,8,9};
		
		for(int i=0;i<ars.length;i++)
		{
			for(int j=i+1;j<ars.length;j++)
			{
				if(ars[i]>ars[j])
				{
					int temp=ars[i];
					
					ars[i]=ars[j];
					
					ars[j] = temp;
				}
			}
		}
		
	
		for(int k=0;k<ars.length;k++)
		{
			sum+=ars[k];
		}
		
		
		
		for (int l = 1; l <= ars[ars.length - 1]; l++) 
		{
			expectedResult+=l;
		
	    }	
		
		int result = expectedResult-sum;
		System.out.println("The Missing Number Is: "+result);
	}
	
	public static void findMissing(int[] arr)
	{	
		int actualSum = 0;         
		
		int expectedSum =0;
		
		for(int i=0;i<arr.length;i++)             // this will give you Actual Sum
		{
			actualSum=arr[i]+actualSum;
		}
		
		for(int i=1; i<=9; i++)                // this will give you expected sum 
		{
			expectedSum+=i;
		}
		
		int missingNumber =expectedSum-actualSum;    // finally minus them and get a missing number 
		
		System.out.println("Missing Number is: "+missingNumber);
	}

}
