package com.tka.task_7;

import java.util.Scanner;

public class ElectricalAutorikshaw extends Autorikshaw{
	private static Scanner scanner=new Scanner(System.in);
	private double batteryCapacity;
	
	
	public ElectricalAutorikshaw() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public ElectricalAutorikshaw(double batteryCapacity) {
		super();
		setBatteryCapacity(batteryCapacity);
	}

	public double getBatteryCapacity() {
		return batteryCapacity;
	}
	public void setBatteryCapacity(double batteryCapacity) {
		this.batteryCapacity = batteryCapacity;
	}
	public void acceptElectricalAutorikshawData() {
		acceptAutorikshawData();
		System.out.println("Enter battery capacity:");
		setBatteryCapacity(scanner.nextDouble());
	}
	public void showElectricalAutorikshawData() {
		showAutorikshawData();
		System.out.println("Battery Capacity:"+getBatteryCapacity());
	}
	
	

}
