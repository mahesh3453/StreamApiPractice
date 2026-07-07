package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Task21 {
	public static void main(String[] args) {
		//Find first element
		List<Integer> numbers = Arrays.asList();
		Optional<Integer> num = numbers.stream().findFirst();
		System.out.println(num);
	}
}
