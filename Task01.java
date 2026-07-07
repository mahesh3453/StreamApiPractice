package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task01 {
	
	
	public static void main(String[] args) {
		
		//Convert list of strings to uppercase
		List<String> words = Arrays.asList("apple", "mango", "banana", "cherry");
		
		List<String> result = words.stream().map(String::toUpperCase).collect(Collectors.toList());
		result.add("Kundan");
		System.out.println(result);
	}
	
	
}
