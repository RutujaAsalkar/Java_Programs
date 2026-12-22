package com.tka.task_8;

public class LandlinePhone extends Phone{

	private boolean hasCord;
	
	public LandlinePhone() {
		super();
		// TODO Auto-generated constructor stub
	}
	public LandlinePhone(boolean hasCord) {
		super();
		setHasCord(hasCord);
	}
	public boolean getHasCord() {
		return hasCord;
	}
	public void setHasCord(boolean hasCord) {
		this.hasCord = hasCord;
	}
	public void acceptLandlinePhoneData() {
		acceptPhoneData();
		System.out.println("Has cord :");
		setHasCord(scanner.nextBoolean());
	}
	public void showLandlinePhoneData() {
		showPhoneData();
		System.out.println("Has Cord:"+getHasCord());
	}
	
	
	

}
