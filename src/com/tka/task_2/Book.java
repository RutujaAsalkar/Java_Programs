package com.tka.task_2;

public class Book {
	private String title;
	private String author;
	private double price;
	
	public Book() {
		
	}
	public Book(String title,String author) {
		setTitle(title);
		setAuthor(author);
		
		
	}
	public Book(String title,String author,double price) {
		setTitle(title);
		setAuthor(author);
		setPrice(price);
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String t1) {
		title = t1;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String a1) {
		author = a1;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double p1) {
		price = p1;
	}
	public void showBook2Data() {
		System.out.println("\n----Book Details----");
		System.out.println("Book Title:"+getTitle());
		System.out.println("Book Author:"+getAuthor());
		System.out.println("Book Price:"+getPrice());
		
	}
	

}
