package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task23 {
	public static void main(String[] args) {
		//Get all unique numbers from multiple lists
		List<List<Integer>> listOfLists = Arrays.asList(
			    Arrays.asList(1, 2, 3,4),
			    Arrays.asList(4, 5, 7, 8),
			    Arrays.asList(6, 7, 8)
			);
		List<Integer> uniqueList = listOfLists.stream().
				flatMap(List::stream).
				distinct().
				collect(Collectors.toList());
		System.out.println(uniqueList);
	}
}
