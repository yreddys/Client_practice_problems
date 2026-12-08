package com.basic.arrays;

public class MissingNumber {

	public static int missing(int arr[]) {

		int n = arr.length + 1;

		int sum = 0;

		int totalSum = n * (n + 1) / 2;

		for (int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
		}

		int missing = totalSum - sum;

		return missing;
	}

	public static void main(String[] args) {

		int arr[] = { 1, 2, 3, 5 };

		int result = missing(arr);

		System.out.println("Missing number: " + result);
	}
}
