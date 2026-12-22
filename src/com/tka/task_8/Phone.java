package com.tka.task_8;

import java.util.Scanner;

public class Phone {
	protected static Scanner scanner=new Scanner(System.in);
	private String companyName;
	private double price;
	
	
	public Phone() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Phone(String companyName, double price) {
		super();
		setCompanyName(companyName);
		setPrice(price);
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public void acceptPhoneData() {
		System.out.println("Enter Company Name:");
		setCompanyName(scanner.next());
		
		System.out.println("Enter Price:");
		setPrice(scanner.nextDouble());
	}
	public void showPhoneData() {
		System.out.println("Company Name:"+getCompanyName());
		System.out.println("Price:"+getPrice());
	}
	
	
	

}

