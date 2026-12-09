package com.basic.strings;

import java.util.*;

public class CharacterFrequency {
	public static void frequency(String s) {
		int n = s.length();
		Map<Character, Integer> map = new HashMap<>();

		for (char ch : s.toCharArray()) {
			map.put(ch, map.getOrDefault(ch, 0) + 1);

		}

		System.out.println(map);
	}

	public static void main(String[] args) {
		String s = "swiss";
		frequency(s);
	}
}
