package com.tka.task_8;

public class BuildingMain {
	public static void main(String[] args) {
		Bricks bricks=new Bricks("Red Soil");
		Lift lift=new Lift(8);
		Building building=new Building(bricks, lift, "Avani");
		System.out.println(building);
		System.out.println();
		
	}

}
