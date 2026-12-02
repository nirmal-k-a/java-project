
public class StudentDetails {

	//student details
	int stid;
	String stName;
	String stPlace;
	
	public StudentDetails(int stid,String stName,String stPlace)
	{
		this.stid=stid;
		this.stName=stName;
		this.stPlace=stPlace;
	}
	
	public void  printdts() 
	{
	 System.out.println("Student ID : " + stid);	
	 System.out.println("Student Name : " + stName);	
	 System.out.println("Student Place : " + stPlace);	
	 
	 
	}
	
	
	public static void main(String[] args) {
		StudentDetails st1=new StudentDetails(101,"nirmal","kottyam");
                       st1.printdts();
           
	}

}
