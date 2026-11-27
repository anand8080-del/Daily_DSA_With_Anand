package practice.dsa.arrays;

import java.util.Arrays;

public class Array20_MoveZeroAtEndRevise {
	
	public static void main(String[] args) {
			
	//move all Zeros at the First
	int arr[] = {1,2,3,4,0,5,0,6,9,6,0,4,0,4,};
	
	moveAllAtEnd(arr);
	

}
	
	public static void moveAllAtEnd(int arr[])
	{
	    for(int i=0;i<arr.length;i++)
	    {
	    	for(int j=0;j<arr.length;j++) //first 0 of arr[i] j become 0, next 0 of arr[i] then j become 1.......
	    	{
	    		
	    	if(arr[i]==0)  
	    	{

   			 int temp = arr[i];    //0
   			 
   			 arr[i] = arr[j];      //0
   			 
   			 arr[j] = temp;       //0
   			
	    	}
	    	
	    	}
	    }
	    
	    System.out.println(Arrays.toString(arr));
		
	}
	
}
