package com.basic.arrays;

import java.util.Arrays;

public class ArrayRotation {

	public static void main(String[] args) {

		int[] arr1 = { 1, 2, 3, 4, 5, 6, 7 };
		int[] arr2 = { 1, 2, 3, 4, 5, 6, 7 };

		int k = 3;

		leftRotate(arr1, k);
		rightRotate(arr2, k);

		System.out.println("Left Rotation:  " + Arrays.toString(arr1));
		System.out.println("Right Rotation: " + Arrays.toString(arr2));
	}

	// LEFT ROTATION
	public static void leftRotate(int[] arr, int k) {

		int n = arr.length;

		if (n == 0)
			return;

		k = k % n;

		// Step 1: Store first k elements
		int[] temp = new int[k];

		for (int i = 0; i < k; i++) {
			temp[i] = arr[i];
		}

		// Step 2: Shift remaining elements to left
		for (int i = k; i < n; i++) {
			arr[i - k] = arr[i];
		}

		// Step 3: Copy temp elements to the end
		for (int i = 0; i < k; i++) {
			arr[n - k + i] = temp[i];
		}
	}

	// RIGHT ROTATION
	public static void rightRotate(int[] arr, int k) {

		int n = arr.length;

		if (n == 0)
			return;

		k = k % n;

		// Step 1: Store last k elements
		int[] temp = new int[k];

		for (int i = 0; i < k; i++) {
			temp[i] = arr[n - k + i];
		}

		// Step 2: Shift remaining elements to right
		for (int i = n - k - 1; i >= 0; i--) {
			arr[i + k] = arr[i];
		}

		// Step 3: Copy temp elements to the beginning
		for (int i = 0; i < k; i++) {
			arr[i] = temp[i];
		}
	}
}
