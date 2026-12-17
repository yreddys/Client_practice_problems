package com.basic.strings;

import java.util.*;

public class LongestSubstringKDistinct {

	public static int longest(String s, int k) {

		int maxLength = 0;

		// Select the starting index
		for (int i = 0; i < s.length(); i++) {

			// Store character frequencies
			Map<Character, Integer> map = new HashMap<>();

			// Expand the substring from starting index i
			for (int j = i; j < s.length(); j++) {

				// Get current character
				char ch = s.charAt(j);

				// Update character frequency
				map.put(ch, map.getOrDefault(ch, 0) + 1);

				// Check whether distinct characters exceed K
				if (map.size() > k) {
					break;
				}

				// Update maximum substring length
				maxLength = Math.max(maxLength, j - i + 1);
			}
		}

		return maxLength;
	}

	public static void main(String[] args) {

		String s = "aabacbebebe";
		int k = 3;

		System.out.println(longest(s, k));
	}
}
