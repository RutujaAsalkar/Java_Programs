package com.tka.task_4;

public class SecondLargestMain {
	public static void main(String[] args) {
		int arr[]=new int[5];
		SecondLargestNumber number=new SecondLargestNumber();
		number.acceptArrayElements(arr);
		number.secondLargest(arr);
		number.displaySecondLargest(arr);
	}

}
