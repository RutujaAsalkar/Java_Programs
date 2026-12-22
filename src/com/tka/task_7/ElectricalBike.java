package com.tka.task_7;

import java.util.Scanner;

public class ElectricalBike extends Bike{
	private static Scanner scanner=new Scanner(System.in);
	private double batteryCapacity;
	
	
	public ElectricalBike() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public ElectricalBike(double batteryCapacity) {
		super();
		setBatteryCapacity(batteryCapacity);
	}

	public double getBatteryCapacity() {
		return batteryCapacity;
	}
	public void setBatteryCapacity(double batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}
	public void acceptElectricalBikeData() {
		acceptBikeData();
		System.out.println("Enter Battery capacity:");
		setBatteryCapacity(scanner.nextDouble());
	}
	public void showElectricalBikeData() {
		showBikeData();
		System.out.println("Battery Capacity:"+getBatteryCapacity());
	}
	
	

}
