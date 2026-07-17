package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task62 {
	public static void main(String[] args) {
		/*
		 * Input: List<String> = ["Java", "Python", "C++"]
		 * Task: Use Collectors.joining() with prefix "[" and suffix "]"
		 * */
		
		List<String> list = Arrays.asList("Java", "Python", "C++");
		
		String result = list.stream().collect(Collectors.joining(", ","[","]"));
		
		System.out.println(result);
	}
}
