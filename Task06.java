package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task06 {
	public static void main(String[] args) {
		//Square all numbers (only even numbers)
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
		List<Integer> result = numbers.stream().
				filter(num -> num % 2 == 0).
				map(n -> n*n).
				collect(Collectors.toList());
		System.out.println(result);
	}
}
