package com.basic.java8;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8CharacterFrequencyCounter {

	public static void main(String[] args) {

		String s = "hello reddy";

		Map<Character, Long> result = s.chars()
				.mapToObj(c -> (char) c)
				.filter(c -> c != ' ')
				.collect(Collectors.groupingBy(Function.identity(),
						LinkedHashMap::new, Collectors.counting()));

		result.forEach((character, count) 
				-> System.out.println(character + "=" + count));
	}
}