package com.tka.task_3;

import java.util.Scanner;

public class ArrayDivisibleBy3and5 {
	public boolean divisible3and5(int num) {
		
			if(num%3==0 && num%5==0) {
				return true;
			}
			else {
				return false;
			}
		}
		
	
	public void acceptElement(int arr[]) {
		Scanner scanner=new Scanner(System.in);
		System.out.println("Enter numbers divisible by 3 and 5:");
		for(int i=0;i<arr.length;i++) {
			int num=scanner.nextInt();
			if (divisible3and5(num)) {
                arr[i] = num;
            }
			else {
				System.out.println("Invalid number , Try Again!!");
				i--;
			}
		}
		
	}
	public void displayarray(int y[]) {
		System.out.println("Array Elements:");
		for(int i=0;i<y.length;i++) {
			System.out.println(y[i]);
		}
		
		
	}

}
