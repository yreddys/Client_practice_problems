package com.basic.strings.basic;

public class StringReverseWords {

	public static String reverse(String s) {

		// Split the sentence into individual words
		String[] words = s.split(" ");

		// Initialize an empty string
		String reverse = "";

		// Iterate from the last word to the first word
		for (int i = words.length - 1; i >= 0; i--) {

			// Append each word to the result
			reverse = reverse + words[i] + " ";
		}

		// Remove the extra space at the end
		return reverse.trim();
	}

	public static void main(String[] args) {

		String s = "hello reddy java";

		String result = reverse(s);

		System.out.println(result);
	}
}
