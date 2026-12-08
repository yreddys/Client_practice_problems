package com.basic.arrays;

public class MergeTwoArrays {

	public static void merge(int arr1[], int arr2[]) {

		int n1 = arr1.length;
		int n2 = arr2.length;

		int newArray[] = new int[n1 + n2];

		// Copy first array
		for (int i = 0; i < n1; i++) {
			newArray[i] = arr1[i];
		}

		// Copy second array
		for (int i = 0; i < n2; i++) {
			newArray[n1 + i] = arr2[i];
		}

		// Print merged array
		for (int i = 0; i < newArray.length; i++) {
			System.out.print(newArray[i] + " ");
		}
	}

	public static void main(String[] args) {

		int arr1[] = { 1, 2, 3 };
		int arr2[] = { 4, 5, 6 };

		merge(arr1, arr2);
	}
}