package practice.dsa.arrays02_LogicalProblemString;

import java.util.Arrays;

public class String03_ReverseEachWordInString {
	
	public static void main(String[] args) {

//       String name="i love java Programming";
//       String expOpt="Programming java love i";
//       
//       String[] str = name.split(" ");  //Inside this method that things you have to add it Will Split Using that Content
//       
//       for(int i=0;i<str.length;i++)
//       {
//    	   String reverse="";
//    	   
//    	   for(int j=str[i].length()-1;j>=0;j--)
//    	   {
//    		   reverse = reverse + str[i].charAt(j);
//    	   }
//    	   
//    	  System.out.print(reverse+" ");
//       }
//       
//       String sentence = "i love java programming";
//       
//       String[] strr = sentence.split(" ");
//       
//      for(int i=strr.length-1;i>=0;i--)
//      {
//    	  System.out.print(strr[i]+" ");
//      }
       
      
      String Str = "i love Java Programmig";
      
      String[] ttr = Str.split(" ");
      
      for(int i=0;i<ttr.length;i++)
      {
    	 String reverse="";
    	 
    	 for(int j=ttr[i].length()-1;j>=0;j--)
    	 {
    		 reverse = reverse+ttr[i].charAt(j);
    	 }
    	 
    	 System.out.print(reverse+" ");
      }
      
     
       
	}

}
