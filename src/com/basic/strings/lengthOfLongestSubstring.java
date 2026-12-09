package com.basic.strings;

import java.util.HashMap;

public class lengthOfLongestSubstring {
	public static int lengthOfLongSubstring(String str) {

		HashMap<Character, Integer> map = new HashMap<>();

		int left = 0;
		int maxLength = 0;

		for (int right = 0; right < str.length(); right++) {

			char ch = str.charAt(right);

			// Check whether character already exists
			if (map.containsKey(ch)) {

				// Move left pointer
				left = Math.max(left, map.get(ch) + 1);
			}

			// Store character and its latest index
			map.put(ch, right);

			// Calculate substring length
			maxLength = Math.max(maxLength, right - left + 1);
		}

		return maxLength;
	}

	public static void main(String[] args) {
		String str = "abcabcbb";

		System.out.println(lengthOfLongSubstring(str));
	}
}
