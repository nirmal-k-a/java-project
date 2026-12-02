package oopsPg;
              // Encapsulation
public class EncapsulationPgm {

 private int stid;
 private String stName;
 private int stAge;	
	
	
	public int getStid() {
	return stid;
}
 public void setStid(int stid) {
	this.stid = stid;
 }

 public String getStName() {
	return stName;
 }

 public void setStName(String stName) {
	this.stName = stName;
 }

 public int getStAge() {
	return stAge;
 }

 public void setStAge(int stAge) {
	this.stAge = stAge;
 }

	public static void main(String[] args) {
		//Encapsulation
		EncapsulationPgm ob=new EncapsulationPgm();
                         ob.setStid(101);
                         ob.getStid();
                         
                         
	}

}
