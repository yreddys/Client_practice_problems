package com.basic.arrays;

import java.util.Arrays;

public class reverseArray {
	// Create a new array and copy elements in reverse order
	public static int[] reverseArray1(int arr[]) {
		int revArr[] = new int[arr.length];
		for (int i = 0; i < arr.length; i++) {
			revArr[i] = arr[arr.length - 1 - i];

		}
		return revArr;

	}

//	Start.
//	Take the input array.
//	Initialize left = 0 (first index).
//	Initialize right = arr.length - 1 (last index).
//	Check whether left < right.
//	If the condition is true:
//	- Store arr[left] in a temporary variable temp.
//	- Assign arr[right] to arr[left].
//	- Assign temp to arr[right].
//	- Increment left by 1.
//	- Decrement right by 1.

	public static int[] reverseArray2(int arr[]) {
		int left = 0;
		int right = arr.length - 1;
		while (left < right) {
			int temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp;
			left++;
			right--;
		}
		return arr;

	}

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5 };
		System.out.println("Original Array" + Arrays.toString(arr));
		// int[] result = reverseArray1(arr);
		int[] result = reverseArray1(arr);

		System.out.println("Reversed array" + Arrays.toString(result));
	}
}
