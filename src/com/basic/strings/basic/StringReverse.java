package com.basic.strings.basic;

public class StringReverse {
	// Using StringBuilder
	public static String reverseUsingStringBuilder(String s) {

		// Convert String into StringBuilder
		StringBuilder sb = new StringBuilder(s);

		// Reverse the StringBuilder
		sb.reverse();

		// Convert StringBuilder back to String
		return sb.toString();
	}

	// Using char array
	public String reverseUsingCharArray() {

		String s = "hello";

		// Convert String into character array
		char[] arr = s.toCharArray();

		// Initialize an empty string
		String reversed = "";

		// Iterate from last character to first
		for (int i = arr.length - 1; i >= 0; i--) {

			reversed = reversed + arr[i];
		}

		// Return reversed string
		return reversed;
	}

	public static String reverse(String s) {
		int n = s.length();
		String reverse = "";
		for (int i = n - 1; i >= 0; i--) {
			reverse = reverse + s.charAt(i);

		}
		return reverse;
	}
	

	public static void main(String[] args) {
		String s = "reddy";
		String result = reverse(s);
		System.out.println(result);
	}
}
