package com.tka.task_7;

import java.util.Scanner;

public class Bike extends Vehicle{
	private static Scanner scanner=new Scanner(System.in);
	private String model;
	private int engineCC;
	
	
	public Bike() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Bike(String model, int engineCC) {
		super();
		setModel(model);
		setEngineCC(engineCC);
	}

	public String getModel() {
		return model;
	}
	public void setModel(String model) {
		this.model = model;
	}
	public int getEngineCC() {
		return engineCC;
	}
	public void setEngineCC(int engineCC) {
		this.engineCC = engineCC;
	}
	public void acceptBikeData() {
		acceptVehicleData();
		System.out.println("Enter Bike Model:");
		setModel(scanner.next());
		
		System.out.println("Enter EngineCC:");
		setEngineCC(scanner.nextInt());
	}
	public void showBikeData() {
		showVehicleData();
		System.out.println("Bike Model:"+getModel());
		System.out.println("Bike EngineCC:"+getEngineCC());
	}
	
	

}
