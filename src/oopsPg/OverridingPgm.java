package oopsPg;

/// OVER RIDING METHOD
class Parentt {
    public void job()

{
  	System.out.println("Doctor");
}
public void edu() {
	System.out.println("MD");
}   
}

class Son extends Parentt {

	@Override
	public void job() {
		System.out.println("Engineer");     /// source / override / impliment method
		super.job();
	}

	@Override
	public void edu() {
		System.out.println("B tech");
		super.edu();
	}
	
}


public class OverridingPgm {

	public static void main(String[] args) {
		Son ob=new Son();
		ob.job();
		ob.edu();
		
	}

}
