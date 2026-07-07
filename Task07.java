package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task07 {
	public static void main(String[] args) {
		//Convert stream to list
		
		List<String> words = Arrays.asList("Java", "Stream", "API");
		List<String> result = words.stream().collect(Collectors.toList());
		System.out.println(result);
	}
}
