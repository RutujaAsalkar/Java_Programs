package com.tka.task_1;

public class CountObject {
	private static int count=0;
	
	public CountObject() {
		count++;
		
	}

	public static int getCount() {
		return count;
	}

	public void setCount(int Count) {
		count = Count;
	}
	public void showCountObjectData() {
		System.out.println("Total Objects Created:"+getCount());
	}

}
