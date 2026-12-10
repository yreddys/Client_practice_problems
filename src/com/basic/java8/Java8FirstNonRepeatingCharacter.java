package com.basic.java8;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8FirstNonRepeatingCharacter {

	public static void main(String[] args) {

		String s = "hello reddy";

		Map<Character, Long> result = s.chars()
				.mapToObj(c -> (char) c)
				.filter(c -> c != ' ')
				.collect(Collectors.groupingBy(Function.identity(),
						LinkedHashMap::new, Collectors.counting()));

		result.entrySet().stream()
		.filter(entry -> entry.getValue() == 1)
		.map(Map.Entry::getKey).findFirst()
	    .ifPresent(System.out::println);
	}
}