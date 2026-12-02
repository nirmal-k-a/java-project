package oopsPg;
      ////  Abstract Method /// Abstraction
abstract class Car {
	
	abstract public void speed();
	abstract public void mileage();	
	public void wheels() {
		System.out.println("Car Wheels");   //Exmple: Regular  Method
	}
	
}
class kia extends Car {

	@Override
	public void speed() {
		System.out.println("kia speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("kia mileage");
		
	}
	
}
	
class Honda extends Car {

	@Override
	public void speed() {
		System.out.println("Honda speed");
		
	}

	@Override
	public void mileage() {
		System.out.println("Honda mileage");
		
	}
	
}

public class AbsractionPgm {

	public static void main(String[] args) {
	   kia ob=new kia();
	   ob.speed();
	   ob.mileage();
	   ob.wheels();
	   Honda ob1=new Honda();
	   ob1.speed();
	   ob1.mileage();
	   ob1.wheels();

	}

}
