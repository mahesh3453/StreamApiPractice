package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class FilteringName {
	public static void main(String[] args) {
		List<String> names = Arrays.asList("Mahesh","Kshitija","Disha","Mahu","Sinthukali");
		
		names.stream().
		filter(
				str -> str.startsWith("M")).
				sorted((s1,s2) -> s2.compareTo(s1)).
				distinct().
				forEach(System.out::println);;
	}
}
