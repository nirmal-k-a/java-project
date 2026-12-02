package monkeypgm;

class BasicAnimal   {
	public void eat() 
	{
		System.out.println("Eat Method");
	}
	
    public void sleep()  
    {
    	System.out.println("Sleep Method");
    }
	
}
class Monkey extends BasicAnimal{
	   public void jumb() 
	   {
		   System.out.println("Jumb Method");		
	   }
	   public void bite()
	   {
		   System.out.println("Byte Method");
	   }
}
class Human extends Monkey {
	  public void speak()  {
		  System.out.println("Speak Method");
	  }
}


public class Inheritancetask {

	public static void main(String[] args) {
		Human ob=new Human();
		ob.bite();
		ob.eat();
		ob.sleep();
		ob.speak();
		ob.jumb();

	}

}
