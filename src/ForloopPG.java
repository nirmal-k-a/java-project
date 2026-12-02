
public class ForloopPG {

	public static void main(String[] args) {
		//  simple for loop
		
		for(int i =1; i<=10;i++) {
			
			
			System.out.println(i);
		}
		
		for(char i=1; i<=10;i++)
			System.out.println("Nirmal");
		
		for(char i=1; i<=10;i++)
			System.out.println("luminar");
		
		
		//1*5=5
		int n=5;
		for(int i =1;i<=10;i++)
			
		{
				System.out.println(i+"*"+n+"="+(i*n));
				
		}
			
		//factorial 5!=5*4*3*2*1 =120
		
		int num=6;
		int fact=1;
		for(int i=1; i<=num;i++) //1  2 3 4 5 6
		{
			fact=fact*i;//1*2=2   2*3=6    6*4=24    24*5=120
		}
		
		System.out.println("Factorial value of 6= "+fact);
		
		
		
	}

}

     
      