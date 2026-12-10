package com.basic.java8;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Java8WordFrequencyCounter {

	public static void main(String[] args) {

		String s = "hello reddy sekhar reddy hello";

		Map<String, Long> result = Arrays.stream(s.split(" "))
				.collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

		result.forEach((word, count) -> System.out.println(word + "=" + count));
	}
}