package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task15 {
	public static void main(String[] args) {
		//Sort integers ascending
		List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 9, 3);
		List<Integer> result = numbers.stream().sorted().collect(Collectors.toList());
		System.out.println(result);
	}
}
