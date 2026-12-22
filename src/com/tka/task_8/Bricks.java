package com.tka.task_8;

public class Bricks {
	private String bricksName;
	
	public Bricks() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Bricks(String bricksName) {
		super();
		setBricksName(bricksName);
	}

	public String getBricksName() {
		return bricksName;
	}

	public void setBricksName(String bricksName) {
		this.bricksName = bricksName;
	}

	@Override
	public String toString() {
		return "Bricks [bricksName=" +  getBricksName();
	}
	
	
	
	
	

}
