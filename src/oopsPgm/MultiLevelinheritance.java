package oopsPgm;

class Dog 
{
	public void dogMethod() 
	{
	     System.out.println("Dog Details");	
	}
	
}
class BabyDog extends Dog 
{
	    public void babyMethod() 
       
     {   
    	 System.out.println("Baby dog details");
     
	 }
}
class Pupy extends BabyDog 
    {
	    public void pupyMethod() 
	    {
		  System.out.println("Pup details");
	    }
	
    } 
	    
    

	    		
public class MultiLevelinheritance {

	public static void main(String[] args) {		
		Pupy  ob=new Pupy();
		ob.babyMethod();
		ob.babyMethod();
		ob.dogMethod();
		ob.pupyMethod();
	}

}
	 
