package arrayprogram;

import java.util.Scanner;

public class MultiNumArray {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter row size");
		int rowSize=sc.nextInt();
		System.out.println("Enter column size");
		int columnSize=sc.nextInt();
		
		int [][] arr=new int[rowSize][columnSize];
		
		System.out.println("Enter the numbers");
		
		
		for(int i=0;i<rowSize;i++)
		{
		        for(int j=0;j<columnSize;j++)
		        {
		        	arr[i][j]=sc.nextInt();
		        	}
		        }
		
		for(int i=0;i<rowSize;i++)
		{
			for(int j=0;j<columnSize;j++)
				
			{
				System.out.println(arr[i][j]);
			}
		}
		
		
	}

}
