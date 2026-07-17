package com.nit.StreamAPI;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task69 {
	public static void main(String[] args) {
		/*
		 * Input: String = "swiss"
		 * Task: Return first character that appears only once (using LinkedHashMap
		 * collector)
		 */

		String input = "swiss";

		Optional<Character> firstNonRepeated = input.chars()
				.mapToObj(ch -> (char) ch)
				.collect(Collectors.groupingBy(
						Function.identity(),
						LinkedHashMap::new,
						Collectors.counting()))
				.entrySet().stream()
				.filter(entry -> entry.getValue() == 1)
				.map(Map.Entry::getKey)
				.findFirst();

		if (firstNonRepeated.isPresent()) {
			System.out.println("First non-repeated character is: " + firstNonRepeated.get());
		} else {
			System.out.println("No non-repeated character found.");
		}
	}
}
