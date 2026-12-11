package com.tka.task_4;

public class SecondSmallestMain {
	public static void main(String[] args) {
		int arr[]=new int[5];
		SecondSmallestNumber number=new SecondSmallestNumber();
		number.acceptArrayElements(arr);
		number.secondSmallest(arr);
		number.displaySecondLargest(arr);
	}

}
