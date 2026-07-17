package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task64 {
	public static void main(String[] args) {
		/*
		 * Partition numbers into even/odd
		 * Input: List<Integer> = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10]
		 * Task: Use Collectors.partitioningBy() to get Map<Boolean, List<Integer>>
		 * */
		
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
		
		Map<Boolean,List<Integer>> evenOdd = numbers.stream().
				collect(Collectors.partitioningBy(n -> n % 2 != 0));
		
		System.out.println(evenOdd);		
	}
}
