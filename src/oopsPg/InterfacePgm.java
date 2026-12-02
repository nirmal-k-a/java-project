package oopsPg;
 
interface BikeAccelaration{
	public void bikeAcc();
}
interface Bike extends BikeAccelaration{
	
	public void wheels();
	//bikeAcc();
}
class Yamaha implements Bike{

	@Override
	public void bikeAcc() {
		System.out.println("bike");
	}

	@Override
	public void wheels() {
	    System.out.println("Yamaha");
	}
	
}

public class InterfacePgm {

	public static void main(String[] args) {
		 Yamaha ob=new Yamaha();
         ob.bikeAcc();
         ob.wheels();
             
	}

}
