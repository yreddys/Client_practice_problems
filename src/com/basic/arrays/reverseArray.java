package com.basic.arrays;

import java.util.Arrays;

public class reverseArray {
	public static int[] reverseArray(int arr[]) {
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
		int[] result = reverseArray(arr);
		
		System.out.println("Reversed array" + Arrays.toString(result));
	}
}
