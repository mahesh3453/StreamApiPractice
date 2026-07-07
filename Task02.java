package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Task02 {
	public static void main(String[] args) {
		//Filter even numbers
		List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
		List<Integer> evens = numbers.stream().filter(num -> num % 2==0).collect(Collectors.toList());
		System.out.println(evens);
	}
}
