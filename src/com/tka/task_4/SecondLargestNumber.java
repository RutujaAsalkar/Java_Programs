package com.tka.task_4;

import java.util.Scanner;

public class SecondLargestNumber {
	private static Scanner scanner=new Scanner(System.in);
	public static int secondLargest(int arr[]) {
		int largest,secondLargest;
		
		if(arr[0]>arr[1]) {
			largest=arr[0];
			secondLargest=arr[1];
		}else {
			largest=arr[1];
			secondLargest=arr[0];
		}
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>largest) {
				secondLargest=largest;
				largest=arr[i];
			}
			else if(arr[i]>secondLargest && arr[i]!=largest) {
				secondLargest=arr[i];
			}
		}
		
		return secondLargest;
	}
    public void acceptArrayElements(int arr[]) {
    	System.out.println("Enter array elements:");
    	for(int i=0;i<arr.length;i++) {
    		arr[i]=scanner.nextInt();
    	}
   
    	}
 	public void displaySecondLargest(int arr[]) {
		System.out.println("second Largest number:"+secondLargest(arr));
    	
    }

}
