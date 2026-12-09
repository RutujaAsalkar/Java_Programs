package com.tka.task_2;


public class AccountMain {
	public static void main(String[] args) {
		Account a1=new Account();
        Account a2 = new Account("123456789", 5000);
        Account a3 = new Account("132456374", -500);
        Account a4=new Account("",-200);
		
		a1.displayAccountData();
		a2.displayAccountData();
		a3.displayAccountData();
		a4.displayAccountData();
		
		
	}

}
