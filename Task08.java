package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task08 {
	public static void main(String[] args) {
		//Join strings with comma delimiter
		List<String> names = Arrays.asList("Alice", "Bob", "Charlie");
		String result = names.stream().collect(Collectors.joining(", "));
		System.out.println(result);
	}
}
