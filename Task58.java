package com.nit.StreamAPI;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task58 {
	public static void main(String[] args) {
		/*
		 * Input: List<String> = ["apple", "bat", "cat", "banana", "dog", "elephant"]
		 * Task: Group strings by their length using Collectors.groupingBy()
		 * */
		
		List<String> list = List.of("apple", "bat", "cat", "banana", "dog", "elephant");
		
		Map<Integer,List<String>> result = list.
				stream().
				collect(Collectors.groupingBy(String::length));
		System.out.println(result);
	}
}
