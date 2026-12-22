package com.tka.task_8;

public class Lift {
	private int capacity;
	
	public Lift() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Lift(int capacity) {
		super();
		setCapacity(capacity);
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	@Override
	public String toString() {
		return "Lift [capacity=" + getCapacity() + "]";
	}
	
	
	

}
