package com.tka.task_8;



public class Employee {
	
	private Login login;
	private Laptop laptop;
	private String employeeName;
	
	

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public Employee(Login login, Laptop laptop,String employeeName) {
		super();
		setLogin(login);
		setEmployeeName(employeeName);
		setLaptop(laptop);
	}


	public Login getLogin() {
		return login;
	}

	public void setLogin(Login login) {
		this.login = login;
	}
	

	public String getEmployeeName() {
		return employeeName;
	}


	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	


	public Laptop getLaptop() {
		return laptop;
	}


	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}


	@Override
	public String toString() {
		return "Employee [login=" + getLogin() + ", laptop=" + getLaptop() + ", employeeName=" + getEmployeeName() + "]";
	}
	

}
