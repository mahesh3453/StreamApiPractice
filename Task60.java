package com.nit.StreamAPI;

import java.util.Comparator;
import java.util.List;

public class Task60 {
	public static void main(String[] args) {
		/*
		 * Input: List<Integer> = [10, 20, 4, 45, 99, 99, 3]
		 * Task: Find second highest distinct number using streams (no sorting via Collections.sort) 
		 * */
		
		List<Integer> numbers = List.of(10, 20, 4, 45, 99, 99, 3);
		Integer result = numbers.stream().
				distinct().
				sorted(Comparator.reverseOrder()).
				skip(1).findFirst().orElseThrow();
		System.out.println(result);
	}
}
