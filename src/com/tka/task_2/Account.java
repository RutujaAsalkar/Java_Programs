package com.tka.task_2;

public class Account {
	private String accountNumber;
	private double balance;
	
	public Account() {
		accountNumber=null;
		balance=0.0;
	}
	public Account(String accountNumber,double balance) {
		if(accountNumber ==null ) {
			setAccountNumber(null);
		}
		else if(accountNumber.isEmpty()) {
			setAccountNumber("");
		}
		else {
			setAccountNumber(accountNumber);
		}
        setBalance(balance);

	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNum1) {
		accountNumber = accountNum1;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance1) {
		 balance=balance1;
	}
	
	public void displayAccountData() {
		System.out.println("\n----Account Details----");
		if(getAccountNumber()==null) {
			System.out.println("Account number : Account Number should not be null");
		}
		else if(getAccountNumber().isEmpty()) {

			System.out.println("Account Number:Account number should not be empty");
		}else {
			
			System.out.println("Account Number: " + getAccountNumber());
		}
		if(getBalance()<0.0) {
		
			System.out.println("Account Balance:Balance should not be negative");
		}
		else {
			
			System.out.println("Account Balance:"+getBalance());
			
		}
	
		
		
	}
}
	





