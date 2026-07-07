package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Task05 {
	public static void main(String[] args) {
		//Remove null values from a list
		List<String> list = Arrays.asList("apple", "mango", "cherry", "banana", "ananan", null, null);
		List<String> result = list.stream().
				filter(name -> Objects.nonNull(name)).
				collect(Collectors.toList());
		System.out.println(result);
	}
}
