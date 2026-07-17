package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task68 {
	public static void main(String[] args) {
		/*
		 * Input: List<List<Integer>> = [[1,2,3], [4,5], [6,7,8,9]]
		 * Task: Flatten to single List<Integer> using flatMap()
		 * */
		
		List<List<Integer>> nestedList = Arrays.asList(
				Arrays.asList(1,2,3), Arrays.asList(4,5),Arrays.asList(6,7,8,9)
				);
		
		List<Integer> flattenList = nestedList.stream().flatMap(subList -> subList.stream()).
				collect(Collectors.toList());
		
		System.out.println(flattenList);
	}
}
