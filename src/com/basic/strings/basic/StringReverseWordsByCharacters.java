package com.basic.strings.basic;

public class StringReverseWordsByCharacters {

	public static String reverse(String s) {

		// Split the sentence into individual words
		String[] words = s.split(" ");

		// Initialize an empty result string
		String result = "";

		// Iterate through each word
		for (String word : words) {

			// Reverse the current word
			String reversedWord = "";

			// Iterate from last character to first character
			for (int i = word.length() - 1; i >= 0; i--) {

				// Append each character in reverse order
				reversedWord = reversedWord + word.charAt(i);
			}

			// Append reversed word to the result
			result = result + reversedWord + " ";
		}

		// Remove the extra space at the end
		return result.trim();
	}

	public static void main(String[] args) {

		String s = "hello reddy java";

		String result = reverse(s);

		System.out.println(result);
	}
}
