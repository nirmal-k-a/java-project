import java.util.Scanner;

public class VowelsCount {

	public static void main(String[] args) {
		//  VowelCount
  
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string");
		String s=sc.next();
		char[] c=s.toCharArray();
		int vowelCount=0;
		
		for(char temp:c) // h e l l o
			
			
			
		{
			if(temp=='a'||  temp=='e'||  temp=='i' ||temp=='o' ||temp=='u')
			{
		     vowelCount++;
			}
			
			
				System.out.println("Total number of vowels in  entered string : " +  vowelCount);
			
			
	}
  
	}
}
