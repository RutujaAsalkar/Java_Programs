package com.tka.task_8;

public class Laptop {
	private String brand;
	
	public Laptop() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Laptop(String brand) {
		super();
		setBrand(brand);
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	@Override
	public String toString() {
		return "Laptop [brand=" + getBrand() + "]";
	}
	
	
	
	
	

}
