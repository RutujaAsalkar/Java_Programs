package com.tka.task_7;

public class VehicleMain {
	public static void main(String[] args) {
		Car car=new Car();
		Bike bike=new Bike();
		Autorikshaw autorikshaw=new Autorikshaw();
		
		ElectricalCar electricalCar=new ElectricalCar();
		ElectricalBike electricalBike=new ElectricalBike();
		ElectricalAutorikshaw autorikshaw2=new ElectricalAutorikshaw();
		
		System.out.println("\n----Car Details----");
		car.acceptCarData();
		car.showCarData();
		
		System.out.println("\n----Bike Details----");
		bike.acceptBikeData();
		bike.showBikeData();
		
		System.out.println("\n----Autorikshaw Details----");
		autorikshaw.acceptAutorikshawData();
		autorikshaw.showAutorikshawData();
		
		System.out.println("\n----Electrical Car Details----");
		electricalCar.acceptElectricalCarData();
		electricalCar.showElectricalCarData();
		
		System.out.println("\n----Electrical Bike Data----");
		electricalBike.acceptElectricalBikeData();
		electricalBike.showElectricalBikeData();
		
		System.out.println("\n----Electrical Autorikshaw Data----");
		autorikshaw2.acceptElectricalAutorikshawData();
		autorikshaw2.acceptElectricalAutorikshawData();
	}

}
