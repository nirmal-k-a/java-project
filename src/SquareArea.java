
public class SquareArea {

	public void  squareArea() {
		
		int a =5;
		int area=a*a;
		System.out.println("Square area: " +area);
	}
	
	public void circleArea(int r) {
		double area=3.14*r*r;
		System.out.println("Circle area:" + area);
	}
	
	public int rectArea()
	{
		int l=4, b=5;
		int area=l*b;
		return area;
	}	
	
	public double traingleArea (int b,int h) 
	{
		double area=05.*b*h;
		return area;
	}
	
	
	public static void main(String[] args) {
		 SquareArea ob=new SquareArea();
		 ob.squareArea();
		 ob.circleArea(9);
		 System.out.println(ob.rectArea());
		 System.out.println(ob.traingleArea(4, 9));
		 
		
		
	}

}
