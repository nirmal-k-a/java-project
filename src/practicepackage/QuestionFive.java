package practicepackage;

import java.util.Scanner;

public class QuestionFive {

	public static void main(String[] args) {
		// Question 5 reverse number
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please Enter the Number");
	    int revNum=sc.nextInt();
		
		///reversing the user input
		int rev=0;
		int rem=0;

		   while (revNum>0)
		   {
			  rev=revNum%10;
			  rem=rem*10+rem;
			  revNum=revNum/10;
			  {
				  System.out.println(" Your reversed number is : " + rev );
			  }
			   
			   
		   }
	}

}
