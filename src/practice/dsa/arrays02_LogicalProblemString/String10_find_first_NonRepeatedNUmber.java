package practice.dsa.arrays02_LogicalProblemString;

public class String10_find_first_NonRepeatedNUmber {
	
	public static void main(String[] args) {
		
        String ssms = "maharashtra";
       
        // take the count of Each Element and that element Count first Element Count is 1 that is the firt nonrepeated Number
        
        boolean[] bo = new boolean[ssms.length()];
        
        char[] chhr = ssms.toCharArray();
        
        for(int i=0;i<chhr.length;i++)
        {
        	if(bo[i]==true)
        	{
        		continue;
        	}
        	int counter=1;
        	
        	for(int j=i+1;j<chhr.length;j++)
        	{
        		if(chhr[i]==chhr[j])
        		{
        			counter++;
        			bo[j]=true;
        			
        		}
        	}
        	
        	if(counter==1)
        	{
        		System.out.println("The first Non Repeated Number is: "+chhr[i]);
        		break;
        	}
        }
	}

}
