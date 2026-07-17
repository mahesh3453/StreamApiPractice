package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task63 {
	public static void main(String[] args) {
		/*
		 * Input: List<Integer> = [1, 2, 3, 2, 4, 5, 1, 6]
		 * Task: Return only the duplicate elements (distinct)
		 * */
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 5, 1, 6);
		
		List<Integer> duplicateNumbers = numbers.stream().
				collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).
				entrySet().stream().
				filter(n -> n.getValue() > 1).
				map(n -> n.getKey()).
				collect(Collectors.toList());
		
		System.out.println(duplicateNumbers);
	}
}
