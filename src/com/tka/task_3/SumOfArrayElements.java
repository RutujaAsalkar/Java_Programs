package com.tka.task_3;

import java.util.Scanner;

public class SumOfArrayElements {
	public int sumOfArray(int arr[]){
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		
		return sum;
		
	}
	public void acceptData(int y[]) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter Array Elements: ");
		for(int i=0;i<y.length;i++) {
		 y[i]=scanner.nextInt();
		}
	}

}
