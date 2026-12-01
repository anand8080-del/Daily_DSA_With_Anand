package practice.dsa.arrays02_LogicalProblemString;

import java.util.Arrays;

public class String03_ReverseEachWordInString {
	
	public static void main(String[] args) {

       String name="i love java Programming";
       
       String[] str = name.split(" ");  //Inside this method that things you have to add it Will Split Using that Content
       
       for(int i=0;i<str.length;i++)
       {
    	   String reverse="";
    	   
    	   for(int j=str[i].length()-1;j>=0;j--)
    	   {
    		   reverse = reverse + str[i].charAt(j);
    	   }
    	   
    	  System.out.print(reverse+" ");
       }
       
       
	}

}
