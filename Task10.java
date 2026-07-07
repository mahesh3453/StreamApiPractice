package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Task10 {
	public static void main(String[] args) {
		//Convert to Set
		List<String> names = Arrays.asList("A", "B", "C", "A", "B");
		Set<String> set = names.stream().collect(Collectors.toSet());
		System.out.println(set);
	}
}
