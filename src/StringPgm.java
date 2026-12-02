import java.util.Scanner;

public class StringPgm {

	public static void main(String[] args) {
		// String method
		
		String s="Hello";
		String s1="Aug batch";
        String s2="hello";
        
        System.out.println(s+s1);
        
        // concat()
        
        System.out.println(s.concat(s1));
        
        //equals()
        System.out.println(s.equals(s2));
        System.out.println(s.equalsIgnoreCase(s2));
        
        //toUpperCase() and toLowerCase()
        System.out.println(s2.toUpperCase());
        System.out.println(s.toLowerCase());
        
        //Length()
        System.out.println(s.length());
        
        //contains()
        System.out.println(s1.contains(s));
        
        //trim() 
        String s3="     hi";
        System.out.println(s3);
        System.out.println(s3.trim());
        
        //replace()
        String s4="Hello world";
        System.out.println(s4.replace("Hello ", "Hi  "));
        
        //StartsWith and EndWith()
        System.out.println(s4.startsWith("Hello"));
        System.out.println(s4.endsWith("world"));
        
        //toCharArray()
        char[] cArray=s4.toCharArray(); // H e l l o
        //for -each loop 
        for(char temp : cArray)  //temp=e
        {
        	System.out.println(temp);
        }
        
        //split()
        
        String greet="Welcome to Luminar";
        String[] grt=greet.split(" ");
        
        for(String temp:grt)
        {
        	System.out.println(temp);
        }
        
   
        
        
        
        
        
        
        
        
	}

}
