
class Member 
	 {
		String name;
		    int age;
	  int phoneNo;
	  String addresS;
	  public void printDetails()
	  
	  {
		  System.out.println("Enter name :" +name);
		  System.out.println("Enter age:"+ age);
		  System.out.println("Enter phone number:"+ phoneNo);
		  System.out.println("Enter address :"+ addresS);
		
	  }	
	}
	class Employee extends Member{
		
		String memberspecilization;
	}
		
class Manager extends Member{
	String Departmet;

public class InheritanceTaskPg {

	public static void main(String[] args) {
		Employee ob=new Employee();
		ob.name="appu";
		ob.age=24;
		ob.phoneNo=12345;
		ob.addresS="company";
		ob.printDetails();
		System.out.println(ob.memberspecilization);
	
	}

}

}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	