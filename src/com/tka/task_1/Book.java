package com.tka.task_1;

import java.util.Scanner;

public class Book {
	private String bookName;
	private String authorName;
	private double price;
	private int quantity;
	
	public Book() {
		acceptBookData();
		showBookData();
	}
	public Book(String bookName,String authorName,double price,int quantity) {
		setBookName(bookName);
		setAuthorName(authorName);
		setPrice(price);
		setQuantity(quantity);
	}
	
	
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String BookName) {
		bookName = BookName;
	}
	public String getAuthorName() {
		return authorName;
	}
	public void setAuthorName(String AuthorName) {
		authorName = AuthorName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double Price) {
		price = Price;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int Quantity) {
	    quantity = Quantity;
	}
	
	public void acceptBookData() {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Book Name:");
		setBookName(scanner.next());
		
		System.out.println("Enter Author Name:");
		setAuthorName(scanner.next());
		
		System.out.println("Enter Price :");
		setPrice(scanner.nextDouble());
		
		System.out.println("Enter Quantity:");
		setQuantity(scanner.nextInt());
	}
	public void showBookData() {
		System.out.println("\n----Book Details----");
		System.out.println("Book Name:"+getBookName());
		System.out.println("Author Name:"+getAuthorName());
		System.out.println("Price: Rs."+getPrice());
		System.out.println("Quantity:"+getQuantity());
	}
	
	
	
	

}
