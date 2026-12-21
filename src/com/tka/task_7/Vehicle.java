package com.tka.task_7;

import java.util.Scanner;

public class Vehicle {
	private static Scanner scanner=new Scanner(System.in);
	private String vehicleNumber;
	private String brand;
	
	public Vehicle() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Vehicle(String vehicleNumber, String brand) {
		super();
		setVehicleNumber(vehicleNumber);
		setBrand(brand);
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}
	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public void acceptVehicleData() {
		System.out.println("Enter Vehicle Number:");
		setVehicleNumber(scanner.next());
		
		System.out.println("Enter Vehicle Brand:");
		setBrand(scanner.next());
	}
	public void showVehicleData() {
		System.out.println("Vehicle Number:"+getVehicleNumber());
		System.out.println("Vehicle Brand:"+getBrand());
	}
	

}
