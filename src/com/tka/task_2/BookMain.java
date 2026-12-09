package com.tka.task_2;



public class BookMain {
	public static void main(String[] args) {
		Book b1=new Book();
		Book b2=new Book("Ramayana","abc");
		Book b3=new Book("Ramayana","abc",450);
		b1.showBook2Data();
		b2.showBook2Data();
		b3.showBook2Data();
		
	}

}
