package practicepackage;

class Car {
	String brand;
	public void startEngine() {
		System.out.println(brand+"Engine Started");
	} 

}
public class CarClassObjt {
			
	public static void main(String[] args) {
		Car myCar=new Car();
		    myCar.brand="tata";
		    myCar.startEngine();

	}

}
