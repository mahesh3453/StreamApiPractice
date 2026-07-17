package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task65 {
	public static void main(String[] args) {
		/*
		 * Find max element in each sublist
		 * Input: List<List<Integer>> = [[1,5,3], [9,2,7], [4,4,4]]
		 * Task: Return List<Integer> of max from each sublist
		 * */
		
		List<List<Integer>>  list = Arrays.asList(Arrays.asList(1,5,3),Arrays.asList(9,2,7),Arrays.asList(4,4,4));
		
		List<Integer> maxElement = list.stream().
				map(subList -> subList.
						stream().
						max(Integer::compareTo).
						orElseThrow()
						).
				collect(Collectors.toList());
		System.out.println(maxElement);
	}
}
