package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task14 {
	public static void main(String[] args) {
		//Partition numbers (>10 / ≤10)
		List<Integer> numbers = Arrays.asList(5, 8, 12, 15, 3, 20, 1);
		
		Map<Boolean, List<Integer>> map = numbers.stream().
				collect(Collectors.partitioningBy(num -> num > 10));
		System.out.println(map);
	}
}
