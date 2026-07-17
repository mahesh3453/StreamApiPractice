package com.nit.StreamAPI;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Task57 {
	public static void main(String[] args) {
		//Find the most repeated character in String
		String str = "Pineapple";
		Character result = str.chars().mapToObj(c -> (char) c).
				collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).
				entrySet().
				stream().
				max(Map.Entry.comparingByKey()).
				get().  
				getKey();
		System.out.println("Most repeated character in String is: "+result);
	}
}
