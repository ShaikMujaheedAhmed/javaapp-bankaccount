package com.mujaheed.java11feb;
import java.util.Scanner;
public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		BankAccount bankAccount1 = new BankAccount();
		
		System.out.print("Enter The Password : ");
		int pass = sc.nextInt();
		
		/*bankAccount1.setAccountNumber("01");
		bankAccount1.setAccountBalance(200000.0);
		bankAccount1.setAccountHolder("Shaik");*/
		
		if(pass == 2020) {
			

			bankAccount1.setAccountNumber("01");
			bankAccount1.setAccountBalance(200000.0);
			bankAccount1.setAccountHolder("Shaik");
			
			System.out.println("Withdraw : 1");
			System.out.println("Deposit  : 2");
			System.out.println("Balance  : 3");
			System.out.println("exit:    :4");
			System.out.println();
			
			boolean start=true;
			
			while(start) {
			
			System.out.print("Enter the Operation : ");
			int operations = sc.nextInt();
			
			switch(operations) {
			
			case 1:
				System.out.print("Enter the Amount to Withdraw :");
				Double amount = sc.nextDouble();
				bankAccount1.withdraw(amount);
				System.out.println("The transaction is Successfull1");
				System.out.println("the Avilable Balance After withdraw is : "+bankAccount1.getAccountBalance());
				
				break;
			case 2:
				System.out.print("Enter the Amount to Deposit :");
				Double dAmount = sc.nextDouble();
				bankAccount1.deposit(dAmount);
				System.out.println("The transaction is Successfull1");
				System.out.println("the Avilable Balance After withdraw is : "+bankAccount1.getAccountBalance());
				
				break;
				
			case 3:
				System.out.println("the avilabele balance is :"+bankAccount1.getAccountBalance());
			
			case 4:
				  System.out.println("Invalid input!");
			      start=false;
				
			}
			
		
		}
		}
		else {
			System.out.println("Incorrect Password! Please try Again");
		}
		
		
		
	}

}
