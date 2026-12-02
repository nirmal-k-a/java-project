package Tvprgm;

       // TV Remote ,Smart TV ,TV    
class TVremote {
	  public void   channels()
	  {
		  System.out.println("Channels");
	  }
	  public void   volume()
	  {
		  System.out.println("Volume");
	  }
	  public void  power()  {
		  System.out.println("Power");
	  }
	  
}

class SmartTv extends TVremote {
	public void screenCast()  {
		System.out.println("Screen Cast ");
	}
	public void wiF()
	{
		System.out.println("WIFI ");
	}	
	public void netflix() 
	{
		System.out.println("Netflix");
	}
	
	
}
class tV extends SmartTv {
	public void tvMode() {
		System.out.println("TV MODE ");
	}
} 

public class TvRemotePg {
	
	public static void main(String[] args) {
		
	 tV ob=new tV();
		ob.channels();
		ob.volume();
		ob.screenCast();
		ob.power();
		ob.tvMode();
		ob.wiF();
		ob.netflix();
	}

}
