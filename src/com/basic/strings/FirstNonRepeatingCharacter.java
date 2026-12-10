package com.basic.strings;

import java.util.HashMap;
import java.util.Map;

public class FirstNonRepeatingCharacter {

	public static void firstNonRepeating(String s) {

		Map<Character, Integer> map = new HashMap<>();

		// Step 1: Count character frequency
		for (char ch : s.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);
		}

		// Step 2: Find first non-repeating character
		for (char ch : s.toCharArray()) {

			if (map.get(ch) == 1) {
				System.out.println(ch);
				return;
			}
		}

		// No non-repeating character found
		System.out.println("No non-repeating character found");
	}

	public static void main(String[] args) {

		String s = "swiss";

		firstNonRepeating(s);
	}
}
