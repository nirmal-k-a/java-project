package bankdemoapp;

import java.util.Scanner;

interface Bank {
	public void accountDetails();
	public void balance();
	public void withdraw();
	public void deposit();	
}
class SBI implements Bank{

	Scanner sc=new Scanner (System.in);
	
	int balance=100000;
	int accNum;
	int withdraw;
	int deposit;
	String bankName="  SBI  ";
	
	@Override
	public void accountDetails() {
		System.out.println("ENTER YOUR ACCOUNT NUMBER :");
		 accNum=sc.nextInt();
		 System.out.println("YOUR ACCOUNT DETAILS : "+ accNum + bankName + " BALANCE ="+balance);
	}

	@Override
	public void balance()
	{
		System.out.println("YOUR CURRENT BALANCE IS :"+balance);	
		
	
		
		
	}

	@Override
	public void withdraw() {
		System.out.println("ENTER THE AMOUNT FOR WITHDRAWAL :");
		withdraw=sc.nextInt();
		balance=balance-withdraw;
		System.out.println("YOUR FINAL BALANCE IS : "+balance);
	}

	@Override
	public void deposit() {
		System.out.println("ENTER DEPOSIT AMOUNT");
		deposit=sc.nextInt();
		balance=balance+deposit;
		System.out.println("YOUR FINAL BALANCE IS :"+balance);
	}			
}
public class BankAppPgm {
			
	public static void main(String[] args) {
		SBI ob=new SBI();
		    ob.accountDetails();
		    ob.balance();
		    ob.deposit();
		    ob.withdraw();
            
	}

}
