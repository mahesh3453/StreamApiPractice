package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task24 {
	public static void main(String[] args) {
		//Frequency of elements
		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 1, 2, 3, 4, 5);
		Map<Integer,Long> frequencyMap = numbers.
				stream().
				collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(frequencyMap);
	}
}
