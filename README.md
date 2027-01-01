//Question: Suppose you have a Map<Employee, List<Device>> that stores which devices are assigned to each employee. Write a method printDeviceCountPerEmployee() that prints each employee's name and how many devices they have.



package threeMonthsTestStudy.test;
import java.util.*;
import java.lang.*;

class Employee {
	
	String name;
	
	public Employee(String name)
	{
		this.name=name;
	}
	
	public String getName()
	{
		return name;
	}
}

class Device {
	
	private String deviceName;
	
	public Device(String deviceName)
	{
		this.deviceName=deviceName;
	}
}

public class Quetion1 {
	
	public static void printDeviceCountPerEmployee(Map<Employee, List<Device>> map)
	{
		for(Map.Entry<Employee, List<Device>> entry : map.entrySet())
		{
			Employee emp = entry.getKey();
			List<Device> device= entry.getValue();
			
			System.out.println(emp.getName()+ " : "+device.size());
		}
	}
	
    public static void main(String[] args)
    {
    	    Employee emp = new Employee("Anand");
    	    Employee emp2 = new Employee("Shivraj");
    	    
    	    List<Device> div = new ArrayList<>();
    	    div.add(new Device("Laptop"));
    	    div.add(new Device("Mouse"));
    	    div.add(new Device("Charger"));
    	    
    	    List<Device> div2 = new ArrayList<>();
    	    div2.add(new Device("BMW"));
    	    div2.add(new Device("Odii"));
    	    div2.add(new Device("Range Rover"));
    	    
    	    Map<Employee,List<Device>> map = new HashMap<>();
    	    
    	    map.put(emp, div);
    	    map.put(emp2, div2);
    	    
    	    
    	    printDeviceCountPerEmployee(map);
    }

}





 package threeMonthsTestStudy.test;
import java.util.*;
import java.lang.*;
import java.util.List;
import java.util.Map;

class Employee1 
{
	String name;
	
	public Employee1(String name) {
		
		this.name=name;
	}
	
	public String getName()
	{
		return name;
	}
}

class Device1 {
	
	String device;
	
	public Device1(String device)
	{
		this.device=device;
	}
}

public class Quetion2 {
	
	public static void countPerDevice(Map<Employee1, List<Device1>> map)
	{
		for(Map.Entry<Employee1, List<Device1>> entry : map.entrySet())
		{
		       Employee1 emp = entry.getKey();
		       
		       List<Device1> div = entry.getValue();
		       
		       System.out.println(emp.getName()+" : "+div.size());
		}
	}
	
	
	public static void main(String[] args)
	{
		Employee1 emp1 = new Employee1("Anand");
		Employee1 emp2 = new Employee1("Shivaaa");
		
		
		List<Device1> list1 = new ArrayList<>();
		
		list1.add(new Device1("lap"));
		list1.add(new Device1("Mouse"));
		list1.add(new Device1("gamer"));
		
		
		Map<Employee1,List<Device1>> map = new HashMap<>();
		
		map.put(emp1, list1);
		map.put(emp2, list1);
		
		countPerDevice(map);
		
		
	}

}





package threeMonthsTestStudy.test;

import java.util.*;
import java.lang.*;


class Customer {
	
	private String service;
	
	private List<String> name;
	
	public Customer(String service, List<String> name)
	{
		this.service=service;
		this.name=name;
		
	}
	
	public String getName()
	{
		return service;
	}
	
	public int getCount()
	{
		return name.size();
	}
	
	
	
}

public class Quetion3 {
	
	public static void main(String[] args) {
	
Customer cc = new Customer("Cable", new ArrayList<>(Arrays.asList("Anand","Samadhan","Shiva")));

Customer cc1 = new Customer("Ithernate", new ArrayList<>(Arrays.asList("Tejas","dada")));


System.out.println(cc.getName()+ " : "+cc.getCount());

System.out.println(cc1.getName() + " : "+cc1.getCount());

	}

}
package threeMonthsTestStudy.test;

import java.util.*;
import java.lang.*;


class Customer {
	
	private String service;
	
	private List<String> name;
	
	public Customer(String service, List<String> name)
	{
		this.service=service;
		this.name=name;
		
	}
	
	public String getName()
	{
		return service;
	}
	
	public int getCount()
	{
		return name.size();
	}
	
	
	
}

public class Quetion3 {
	
	public static void main(String[] args) {
	
Customer cc = new Customer("Cable", new ArrayList<>(Arrays.asList("Anand","Samadhan","Shiva")));

Customer cc1 = new Customer("Ithernate", new ArrayList<>(Arrays.asList("Tejas","dada")));


System.out.println(cc.getName()+ " : "+cc.getCount());

System.out.println(cc1.getName() + " : "+cc1.getCount());

	}

}





package threeMonthsTestStudy.test;
import java.util.*;
import java.lang.*;

class Customeer {
	
	String name;
	String mail;
	
	public Customeer(String name,  String mail)
	{
		this.name=name;
		this.mail=mail;
	}
	
	public String getMail()
	{
		if(mail!=null)
		{
			return mail;
		}
		else {
			
			return "Nulla Mail Is Not Found";
		}
		
	}
	
	public String getName()
	{
		return name;
	}	
	
}

public class Quetion4 {
	
	public static void main(String [] args)
	{
		
		
		Customeer ccs = new Customeer("Anand","Anand@8080");
		Customeer ccs1 = new Customeer("Shivaa","Shiva@8080");
		Customeer ccs2 = new Customeer("sama",null);
		
		
		List<Customeer> l1 = new ArrayList(Arrays.asList(ccs,ccs1,ccs2));
		
		
		System.out.println(ccs.getName() +" : "+ ccs.getMail());
		
		System.out.println(ccs2.getName() +" : "+ ccs2.getMail());
		
		System.out.println(ccs1.getName() +" : "+ ccs1.getMail());


		
	}

}











package threeMonthsTestStudy.test;
//Encapsulation
class Shivaa
{
	private String name;   // inside the Encapsulation Fields are the Private
	private String email;
	private double netWorth;
	
	public Shivaa(String name, String email, double netWorth) {
		
		this.name=name;
		this.email=email;
		this.netWorth=netWorth;
	}
	
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return this.name;
	}
	public void setEmail(String email)
	{
		this.email=email;
	}
	public String getEmail()     // we can get and set the data With the Help of the Getter and The Setter 
	{
	    return this.email;
	}
	public void setNetWorth(double netWorth)
	{
		this.netWorth=netWorth;
	}
	public double getNetWorth()
	{
		return this.netWorth;
	}
	
	public void info(String name)
	{
		this.name=name;
	}
	
	public void info(String name,double netWorth)
	{
		this.name=name;
		this.netWorth=netWorth;
	}
	
	public void info(String name,double netWorth ,String email)   // this is called   as a method Overloading yaar
	{
		System.out.println("name"+ " "+netWorth+" "+ email);
	}
}

public class Quetion5 {
	
	public static void main(String[] args)
	{
		Shivaa ss = new Shivaa("Shivaa","Shiva",200000);
		
		ss.info("Anand",45678,"ertyuio");
	}
	

}

