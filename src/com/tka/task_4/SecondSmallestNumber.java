package com.tka.task_4;

import java.util.Scanner;

public class SecondSmallestNumber {
	private static Scanner scanner=new Scanner(System.in);

	public static int secondSmallest(int arr[]) {
		int smallest,secondSmallest;
		
		if(arr[0]<arr[1]) {
			smallest=arr[0];
			secondSmallest=arr[1];
		}else {
			smallest=arr[1];
			secondSmallest=arr[0];
		}
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<smallest) {
				secondSmallest=smallest;
				smallest=arr[i];
			}
			else if(arr[i]<secondSmallest && arr[i]!=smallest) {
				secondSmallest=arr[i];
		}
		}
		return secondSmallest;
		
	}
	public void acceptArrayElements(int arr[]) {
		    	System.out.println("Enter array elements:");
		    	for(int i=0;i<arr.length;i++) {
		    		arr[i]=scanner.nextInt();
		    	}
		   
		    	}
	public void displaySecondLargest(int arr[]) {
				System.out.println("second Smallest number:"+secondSmallest(arr));
		    	
		    }

}
