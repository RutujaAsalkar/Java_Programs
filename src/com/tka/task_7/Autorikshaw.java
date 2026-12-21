package com.tka.task_7;

import java.util.Scanner;

public class Autorikshaw extends Vehicle{
	private static Scanner scanner=new Scanner(System.in);
	private String model;
	private String passengerCapacity;
	
	
	public Autorikshaw() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Autorikshaw(String model, String passengerCapacity) {
		super();
		setModel(model);
		setPassengerCapacity(passengerCapacity);
	}

	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public String getPassengerCapacity() {
		return passengerCapacity;
	}
	public void setPassengerCapacity(String passengerCapacity) {
		this.passengerCapacity = passengerCapacity;
	}
	public void acceptAutorikshawData() {
		acceptVehicleData();
		System.out.println("Enter Autorikshaw Model:");
		setModel(scanner.next());
		
		System.out.println("Enter Passenger capacity:");
		setPassengerCapacity(scanner.next());
	}
	public void showAutorikshawData() {
		showVehicleData();
		System.out.println("Autorikshaw Model:"+getModel());
		System.out.println("Passenger Capacity:"+getPassengerCapacity());
	}
	
	
}
