package practice.dsa.arrays;

public class Array12_Check_Array_Sortedor_not {
	
	public static void main(String[] args) {
		
		// check whether Array is Sorted or Not if Array Sorted Then Return True OtherWise return false
		
		int[] arr = {1,2,3,4,5,6,7,8,9};
		
		logic(arr);
		
		
//		int [] ars = {12,14,16,18,20,5,24,26,28,30};
//		
//		boolean flag = true;
//		
//		for(int i=0;i<ars.length;i++)
//		{
//			for(int j=i+1;j<ars.length;j++)
//			{
//				if(ars[i]>ars[j])
//				{
//					flag=false;
//					break;
//				}
//			}
//		}
//		
//		if(flag==true)
//		{
//			System.out.print("The Given Array is Sorted");
//		}
//		else {
//			
//			System.out.println("The Given Array Is Not Sorted");
//		}
	
	}
	
	public static void logic(int [] arr)
	{
		
		boolean flag= true;
		
		for(int i=0;i<arr.length;i++)
		{
			for(int j=i+1;j<arr.length;j++)
			{
			     if(arr[i] > arr[j])
			     {
			    	flag=false;
			     }   
			}
		}
		
		if(flag==false)
		{
			System.out.println("this Array is not Sorted: " + flag);
		}
		else 
		{
			System.out.println("this array is Sorted: " + flag);
		}
			
	}

}
 