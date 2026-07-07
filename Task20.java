package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task20 {
	public static void main(String[] args) {
		//Skip first 2 elements
		List<Integer> numbers = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 3);
		List<Integer> result = numbers.stream().skip(2).collect(Collectors.toList());
		System.out.println(result);
	}
}
