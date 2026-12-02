import java.util.Scanner;

public class ReverseNumbr {

	public static void main(String[] args) {
		
	       Scanner sc=new Scanner(System.in);
	       System.out.println("Enter a number");
		   int num =sc.nextInt();  // num=678
		   
		   int rev=0;
		   int rem=0;
		   
		   while(num>0) // 678 
		   {
			   rem=num%10; 
			   rev=rev*10+rem;
			   num=num/10; 
			   
			   
		   }
          
		  System.out.println("Reversed number is :" + rev);
	}

}
