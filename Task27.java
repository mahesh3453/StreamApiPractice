package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task27 {
	public static void main(String[] args) {
		//Find duplicate elements
		List<Integer> list = Arrays.asList(1, 2, 3, 4, 2, 3, 5, 6, 1);
		List<Integer> map = list.stream().
				collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).
				entrySet().
				stream().
				filter(e -> e.getValue()>1).
				map(Map.Entry::getKey).
				collect(Collectors.toList());
		System.out.println(map);
	}
}
