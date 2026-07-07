package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task22 {
	public static void main(String[] args) {
		//Flatten List of Lists
		List<List<Integer>> listOfLists = Arrays.asList(
			    Arrays.asList(1, 2, 3),
			    Arrays.asList(4, 5),
			    Arrays.asList(6, 7, 8)
			);
		List<Integer> flatList = listOfLists.stream().flatMap(List::stream).collect(Collectors.toList());
		System.out.println(flatList);
	}
}
