package com.tka.task_7;

import java.util.Scanner;

public class Car extends Vehicle {
	private static Scanner scanner=new Scanner(System.in);
	private String model;
	private int seatingCapacity;
	
	
	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Car(String model, int seatingCapacity) {
		super();
	     setModel(model);
	     setSeatingCapacity(seatingCapacity);
	}

	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getSeatingCapacity() {
		return seatingCapacity;
	}
	public void setSeatingCapacity(int seatingCapacity) {
		this.seatingCapacity = seatingCapacity;
	}
	public void acceptCarData() {
		acceptVehicleData();
		System.out.println("Enter car model:");
		setModel(scanner.next());
		
		System.out.println("Enter seating capacity:");
		setSeatingCapacity(scanner.nextInt());
	}
	public void showCarData() {
		showVehicleData();
		System.out.println("Car Model:"+getModel());
		System.out.println("Car seating capacity:"+getSeatingCapacity());
	}
	
	

}
