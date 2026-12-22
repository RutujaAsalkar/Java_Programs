package com.tka.task_8;

public class EmployeeMain {
	public static void main(String[] args) {
		Login login=new Login("RA", 1234);
		Laptop laptop=new Laptop("Dell");
		Employee employee=new Employee(login,laptop, "Rutuja Asalkar");
		System.out.println(employee);
		System.out.println();
		
		
	}

}
