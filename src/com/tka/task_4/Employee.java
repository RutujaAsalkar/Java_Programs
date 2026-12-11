package com.tka.task_4;

import java.util.Scanner;

import com.tka.task_3.Student;

public class Employee {
	private String employeeName;
	private double salary;
	private int age;
	private static Employee e[]=new Employee[5];
	private static Scanner scanner=new Scanner(System.in);
	
	
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Employee(String employeeName, double salary,int age) {
		super();
		this.employeeName = employeeName;
		this.salary = salary;
		this.age=age;
	}
	public String getEmployeeName() {
		return employeeName;
	}
	public void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age=age;
	}
	public static void enterEmployeeData() {
		for(int k=0;k<e.length;k++) {
			e[k]=new Employee();
			e[k].acceptEmployeeData();
		}
	}
	public static void displayData() {
		int k=0;
		while(k<e.length) {
			e[k].displayEmployeeData();
			k++;
		}
	}
	public static void sortBysalary(){
		for(int i=0;i<e.length;i++) {
			for(int j=i+1;j<e.length;j++)
			if(e[i].getSalary()>e[j].getSalary()) {
				Employee temp=e[i];
				e[i]=e[j];
				e[j]=temp;
	}
		}
	}
	public static void sortByAge(){
		for(int i=0;i<e.length;i++) {
			for(int j=i+1;j<e.length;j++)
			if(e[i].getSalary()<e[j].getSalary()) {
				Employee temp=e[i];
				e[i]=e[j];
				e[j]=temp;
	}
		}
	}
	public void acceptEmployeeData() {
		System.out.println("Enter Employee Name:");
		setEmployeeName(scanner.next());
		
		System.out.println("Enter Employee Salary:");
		setSalary(scanner.nextDouble());
		
		System.out.println("Enter Employee Age:");
		setAge(scanner.nextInt());
	}
	public void displayEmployeeData() {
		System.out.println("\n----Employee Details----");
		System.out.println("Employee Name:"+getEmployeeName());
		System.out.println("Employee Salary:"+getSalary());
		System.out.println("Employee Age:"+getAge());
	}
	
	

}
