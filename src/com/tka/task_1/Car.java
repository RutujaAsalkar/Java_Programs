package com.tka.task_1;

import java.util.Scanner;

public class Car {
	private String name;
	private String model;
	private String color;
	private double price;
	
	public Car() {
		acceptCarData();
		showCarData();
		
	}
	public Car(String name,String model,String color,double price) {
		setName(name);
		setModel(model);
		setColor(color);
		setPrice(price);
	}
	
	public String getName() {
		return name;
	}
	public void setName(String Name) {
		name = Name;
	}
	public String getModel() {
		return model;
	}
	public void setModel(String Model) {
		model = Model;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String Color) {
		color = Color;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double Price) {
		price = Price;
	}
	
	public void acceptCarData() {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Car Name:");
		setName(scanner.next());
		
		System.out.println("Enter Car Model:");
		setModel(scanner.next());
		
		System.out.println("Enter Car Color:");
		setColor(scanner.next());
		
		System.out.println("Enter Car Price:");
		setPrice(scanner.nextDouble());
		
	}
	
	public void showCarData() {
		System.out.println("\n----Car Details----");
		System.out.println("Car Name:"+getName());
		System.out.println("Model Name:"+getModel());
		System.out.println("Car Color:"+getColor());
		System.out.println("Car Price:"+getPrice());
	}
	
	
	
	

}
