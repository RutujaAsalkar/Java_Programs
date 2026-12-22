package com.tka.task_8;

public class PhoneMain {
	public static void main(String[] args) {
		LandlinePhone landlinePhone=new LandlinePhone();
		CellPhone cellPhone=new CellPhone();
		SmartPhone smartPhone=new SmartPhone();
		
		landlinePhone.acceptLandlinePhoneData();
		System.out.println("\n----Landline Phone Details----");
		landlinePhone.showLandlinePhoneData();
		System.out.println();
		
		cellPhone.acceptCellPhoneData();
		System.out.println("\n----CellPhone Details----");
		cellPhone.showCellPhoneData();
		System.out.println();
		
		smartPhone.acceptSmartPhoneData();
		System.out.println("\n----SmartPhone Details---- ");
		smartPhone.showSmartPhoneData();
	}

}
