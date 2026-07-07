package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task19 {
	public static void main(String[] args) {
		//Get first 3 elements
		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3);
		List<Integer> result = numbers.stream().limit(3).collect(Collectors.toList());
		System.out.println(result);
	}
}
