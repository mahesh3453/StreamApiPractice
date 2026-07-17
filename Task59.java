package com.nit.StreamAPI;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task59 {
	public static void main(String[] args) {
		/*
		 * Input: String = "programming"
		 * Task: Return Map<Character, Long> with count of each character
		 **/
		
		String str = "programming";
		
		Map<Character,Long> result = str.
				chars().
				mapToObj(c -> (char)c).
				collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		System.out.println(result);
	}
}
