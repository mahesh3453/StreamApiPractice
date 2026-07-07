package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class Task09 {
	public static void main(String[] args) {
		//Count elements using collector
		List<String> list = Arrays.asList("apple", "mango", "cherry", null);
		long count = list.stream().filter(Objects::nonNull).collect(Collectors.counting()); 
		System.out.println(count);
	}
}
