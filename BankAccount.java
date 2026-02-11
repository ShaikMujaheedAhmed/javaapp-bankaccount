package com.mujaheed.java11feb;

public class BankAccount {
	private String accountNumber;
	private Double accountBalance;
	private String accountHolder;
	
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public Double getAccountBalance() {
		return accountBalance;
	}
	
	public String getAccountHolder() {
		return accountHolder;
	}
	
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	
	public void setAccountBalance(Double accountBalance) {
		this.accountBalance = accountBalance;
	}
	
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	
	
	
	public void deposit(double amount) {
		accountBalance+=amount;
		
	}
	public void withdraw(double dAmount) {
		accountBalance-=dAmount;
	}
	
}
