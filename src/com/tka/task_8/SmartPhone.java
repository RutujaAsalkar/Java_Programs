package com.tka.task_8;

public class SmartPhone extends Phone{
	private String operatingSystem;
	

	public SmartPhone() {
		super();
		// TODO Auto-generated constructor stub
	}

	public SmartPhone(String operatingSystem) {
		super();
		setOperatingSystem(operatingSystem);
	}

	public String getOperatingSystem() {
		return operatingSystem;
	}

	public void setOperatingSystem(String operatingSystem) {
		this.operatingSystem = operatingSystem;
	}
	public void acceptSmartPhoneData() {
		acceptPhoneData();
		scanner.nextLine();
		System.out.println("Enter Operating system:");
		setOperatingSystem(scanner.nextLine());
	}
	public void showSmartPhoneData() {
		showPhoneData();
		System.out.println("Operating System:"+getOperatingSystem());
	}
	
	

}
