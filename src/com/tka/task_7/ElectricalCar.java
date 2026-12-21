package com.tka.task_7;

import java.util.Scanner;

public class ElectricalCar extends Car{
	private static Scanner scanner=new Scanner(System.in);
	private double batteryCapacity;
	
	
	public ElectricalCar() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public ElectricalCar(double batteryCapacity) {
		super();
		setBatteryCapacity(batteryCapacity);
	}

	public double getBatteryCapacity() {
		return batteryCapacity;
	}
	public void setBatteryCapacity(double batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}
	public void acceptElectricalCarData() {
		acceptCarData();
		System.out.println("Enter Battery Capacity:");
		setBatteryCapacity(scanner.nextDouble());
	}
	public void showElectricalCarData() {
		showCarData();
		System.out.println("Battery Capacity:"+getBatteryCapacity());
	}
	
	

}
