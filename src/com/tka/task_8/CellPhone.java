package com.tka.task_8;

public class CellPhone extends Phone{
	private String simType;
	

	public CellPhone() {
		super();
		// TODO Auto-generated constructor stub
	}

	public CellPhone(String simType) {
		super();
		setSimType(simType);
	}

	public String getSimType() {
		return simType;
	}

	public void setSimType(String simType) {
		this.simType = simType;
	}
	public void acceptCellPhoneData() {
		acceptPhoneData();
		scanner.nextLine();
		System.out.println("Enter sim type:");
		setSimType(scanner.nextLine());
	}
	public void showCellPhoneData() {
		showPhoneData();
		System.out.println("Sim Type:"+getSimType());
	}
	
	

}
