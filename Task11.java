package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task11 {
	public static void main(String[] args) {
		//Group numbers by even and odd
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);
		Map<String,List<Integer>> map = numbers.stream().
				collect(Collectors.groupingBy(num -> num % 2 == 0?"Even":"Odd"));
		System.out.println(map);
	}
}
