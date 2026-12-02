package movies;

public class MovieActors {
    int actid;
	String actorName;
	String Industry;
	String language;
	public void printdetails() {
		System.out.println("Actor id :" + actid);
		System.out.println("Actor name :" + actorName);
		System.out.println("Actor Industry:" + Industry);
		System.out.println("Actor language :" + language);
	}
	
	
	
	public static void main(String[] args) {
		MovieActors act1=new MovieActors();
		act1.actid=1;
		act1.actorName="mohanlal";
		act1.Industry="mollywood";
		act1.language="malayalam";
		act1.printdetails();

		
		
		
	}

}
