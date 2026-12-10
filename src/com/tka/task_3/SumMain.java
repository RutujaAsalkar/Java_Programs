package com.tka.task_3;

public class SumMain {
	public static void main(String[] args) {
		SumOfArrayElements arrayElements=new SumOfArrayElements();
		int arr[]=new int[5];
		arrayElements.acceptData(arr);
		System.out.println("Sum of array elements is:"+arrayElements.sumOfArray(arr));
	}

}
