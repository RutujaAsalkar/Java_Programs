package com.tka.task_3;

import java.util.Scanner;

public class Student {
	private static Scanner scanner=new Scanner(System.in);
	private int stdId;
	private String stdName;
	private int age;
	
	public Student() {
		acceptStudentData();
		showStudentData();
	}
	public Student(int stdId,String stdName,int age) {
		setStdId(stdId);
		setStdName(stdName);
		setAge(age);
	}
	public int getStdId() {
		return stdId;
	}
	public void setStdId(int stdId1) {
		stdId = stdId1;
	}
	public String getStdName() {
		return stdName;
	}
	public void setStdName(String stdName1) {
		stdName = stdName1;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age1) {
		age = age1;
	}
	public void acceptStudentData() {
		System.out.println("\n----Student Details----");
		System.out.println("Enter Student Id:");
		setStdId(scanner.nextInt());
		
		System.out.println("Enter Student Name:");
		setStdName(scanner.next());
		
		System.out.println("Enter Student Age:");
		setAge(scanner.nextInt());
	}
	public void showStudentData() {
		System.out.println("Student Id:"+getStdId());
		System.out.println("Student Name:"+getStdName());
		System.out.println("Student Age:"+getAge());
	}
	

}
