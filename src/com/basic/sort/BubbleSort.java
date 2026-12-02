package com.basic.sort;

import java.util.Arrays;

public class BubbleSort {
	// For ascending order: Swap when the current element is greater than the next
	// element.
	// For descending order: Swap when the current element is smaller than the next
	// element.
	public static int[] bSort(int arr[]) {
		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1 - i; j++) {

				if (arr[j] < arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;

				}

			}

		}
		return arr;

	}

	public static void main(String[] args) {
		int arr[] = { 5, 2, 8, 1, 3 };

		System.out.println("Original Array: " + Arrays.toString(arr));

		int result[] = bSort(arr);

		System.out.println("Sorted Array: " + Arrays.toString(result));
	}
}
