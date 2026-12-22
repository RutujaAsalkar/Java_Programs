package com.tka.task_8;

public class Building {
	private Bricks bricks;
	private Lift lift;
	private String buildingName;
	
	public Building() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Building(Bricks bricks, Lift lift,String BuildingName) {
		super();
		setBricks(bricks);
		setLift(lift);
		setBuildingName(BuildingName);
		
	}
	public Bricks getBricks() {
		return bricks;
	}

	public void setBricks(Bricks bricks) {
		this.bricks = bricks;
	}
	
	public Lift getLift() {
		return lift;
	}

	public void setLift(Lift lift) {
		this.lift = lift;
	}
	public String getBuildingName() {
		return buildingName;
	}
	public void setBuildingName(String buildingName) {
		this.buildingName=buildingName;
	}

	@Override
	public String toString() {
		return "Building [bricks=" + getBricks() + ", lift=" + getLift() + ", buildingName=" + getBuildingName()+ "]";
	}

	

	
	
	
	

}
