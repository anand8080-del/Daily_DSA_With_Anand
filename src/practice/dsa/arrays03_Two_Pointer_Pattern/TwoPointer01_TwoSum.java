package practice.dsa.arrays03_Two_Pointer_Pattern;

import java.util.Arrays;
import java.util.Vector;

public class TwoPointer01_TwoSum {
	
	public static void main(String[] args) {
		
		//becouse of the two pointer No need to use Nested Loop
		//Time Complexity is 0(n)
		//Space Complexity is 0(1)
		
		int[] numbers = {2,7,11,15};  
		
		int target=9;
		
		System.out.println(Arrays.toString(twoSum(numbers, target)));
		
	}

	public static int[] twoSum(int[] numbers, int target)
	{
		int left=0;                   // this is the first Pointer
		int rigth=numbers.length-1;  // this is the Second Pointer
		
		while(left<rigth)
		{
			int sum = numbers[left] + numbers[rigth];
			
			if(sum==target)
			{
				return new int[] {left+1, rigth+1};    
			}
			else if(sum<target)
			{
				left++;
			}
			else 
			{
				rigth--;
			}
		}
		
		return new int[] {};
	}
}
