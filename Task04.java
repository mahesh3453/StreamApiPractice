package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task04 {
	public static void main(String[] args) {
		//Find names starting with “A”
		List<String> names = Arrays.asList("apple", "mango", "cherry", "banana", "ananan");
		List<String> result = names.stream().filter(name -> name.startsWith("a")).collect(Collectors.toList());
		System.out.println(result);
	}
}
