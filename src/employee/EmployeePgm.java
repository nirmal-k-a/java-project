package employee;

public class EmployeePgm {

                ///object	
                
		int empid;
		String empName;
		String empDesgn;
		
	public void printDetails()	
	{
		System.out.println("Employee name:"+empName);
		System.out.println("Employee id:"+empid);
		System.out.println("Employee Designation :"+empDesgn);	
		
	}
	
	public static void main(String[] args) {
		
		         /// Employee 1 Details
		
		EmployeePgm emp1=new EmployeePgm();
        emp1.empid=101;
        emp1.empName="Nirmal";
        emp1.empDesgn="Tester";
        emp1.printDetails();
        
                /// Employee 2 details
        
        EmployeePgm emp2=new EmployeePgm();
        emp2.empid=102;
        emp2.empName="rahul";
        emp2.empDesgn="Doctor";
        emp2.printDetails();
        
		EmployeePgm emp3=new EmployeePgm();
		emp3.empid=103;
		emp3.empName="nithya";
		emp3.empDesgn="chemist";
		emp3.printDetails();
	}

}
