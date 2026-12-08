package com.basic.arrays;

public class commonElementsInTwoArrays {
	public static void common(int arr1[], int arr2[]) {
		int n1 = arr1.length;
		int n2 = arr2.length;
		for (int i = 0; i < n1; i++) {
			for (int j = 0; j < n2; j++) {
				if (arr1[i] == arr2[j]) {

					System.out.print(arr1[i]);

				}

			}

		}

	}

	public static void main(String[] args) {
		int arr1[] = { 1, 2, 3, 4 };
		int arr2[] = { 1, 2, 3, 5, 6 };
		common(arr1, arr2);
	}
}
