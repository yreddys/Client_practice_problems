package com.basic.strings;

import java.util.HashMap;
import java.util.Map;

public class WordsFrequency {
	public static void wordFerquency(String s) {
		String[] words = s.split(" ");
		Map<String, Integer> map = new HashMap<>();
		for (String word : words) {
			map.put(word, map.getOrDefault(word, 0) + 1);

		}
		System.out.println(map);
	}

	public static void main(String[] args) {
		String s = "hello reddy hello reddy sekhar";
		wordFerquency(s);
	}
}
