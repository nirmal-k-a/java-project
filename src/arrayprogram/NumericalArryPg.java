package arrayprogram;

import java.util.Scanner;

public class NumericalArryPg {

	public static void main(String[] args) {
		// NUMERICAL ARRY 
		
		////// MARKS
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter size of array:");
		int arraySize=sc.nextInt();//3
		
		int marks[]=new int [arraySize];//3
		System.out.println("Enter arry elements :");
		
		for(int i=0;i<arraySize;i++)//i=0 1
		
		{
			
			marks[i]=sc.nextInt();// marks[0]=10 marks[1]=20
		}
		
		System.out.println("Entered number :");
		for(int i=0;i<arraySize;i++)
		{
			System.out.println(marks[i]);
		}
		sc.close();
	}

}
