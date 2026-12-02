

class Animal {
	public void eatMethod() {
		System.out.println("Eat Method");
	}
	
	public void sleepMethod() {
		System.out.println("Sleep Method");
	}
	
	
}
class Lion extends Animal{
	public void lionMethod() {
		System.out.println("Lion Properties");
	}
	
}

class Tiger extends Animal   {
	public void tigerMethod() 
	{
		System.out.println("Tiger Method");
	}
}


public class HierarchicalInheritancePg {

	public static void main(String[] args) {
		Lion ob=new Lion();
		ob.eatMethod();
		ob.lionMethod();
		ob.sleepMethod();
			
		Tiger ob1=new Tiger();
		ob1.tigerMethod();
		ob1.eatMethod();
	}

}
