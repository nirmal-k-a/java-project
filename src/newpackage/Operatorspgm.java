package newpackage;

public class Operatorspgm {

	public static void main(String[] args) {
		// Operators 
		
		// Arithmetic operators +,-,/,*,%
			
	
		
	int a = 40, b = 20;
	System.out.println("Value of a+b = " +( a+b) ); // 40+20 =60
	System.out.println("Value of a-b = " +(a-b));
	System.out.println("Value of a*b = " +(a*b));
	System.out.println("Value of a/b = " +(a/b));
	System.out.println("Value of a%b = " +(a%b));
	
	
	// Relational Operators ==,> ,<,>=,<=,!=
	
    System.out.println("Value of a==b:"+ (a==b)); //false
    System.out.println("Value of a>b: " + (a>b));
    System.out.println("value of a<b:"+ (a<b));
    System.out.println("value of a>=b:"+(a>=b));
    System.out.println("value of a<=b:"+ (a<=b));
    System.out.println("value of a!=b:" + (a!= b));
    
    // Assignment operators
    int c=a; // 40
    System.out.println("Value of a+=b :" +(a+=b)); //a=a+b a=60
    System.out.println("value of a--b :" + (a-=b)); // a=a-b=20
    System.out.println("value of a*=b : "+(a*=b));
    System.out.println("value of a/=b: "+(a/=b));
    
    // Logical Operators : &&,||,!
    String userName = "Abc";
    String passWord ="Abc123";
    
    System.out.println(userName=="abcd" && passWord=="Abc123");
    System.out.println(userName=="Abcd"|| passWord =="Abc123");
    System.out.println(!(userName=="Abcd"));
    
    // Unary Operators : increment by 1, --= decrement by 1
    
    int x =5;
    System.out.println(x++); // post increment
    System.out.println(x);
    System.out.println(x--); // post decrement 
    System.out.println(x);
    
    System.out.println(++x);  // 6
    System.out.println(--x);  // 5
    
    // Ternary Operators 
    // Variable name = condition ? "exp1": "exp2"
    
    int c1 =10, c2 =20; // 10>20 
    String  s   = c1>c2?"c1 is greater " : "c2 is greater";
    System.out.println(s);
    
    
    
    // a=40, b = 30 swapping   a=30 , b=40 .... with variable, without variable
    
     
	}

}
