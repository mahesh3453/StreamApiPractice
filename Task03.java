package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;

public class Task03 {
	public static void main(String[] args) {
		//count numbers greater than 10
		List<Integer> numbers = Arrays.asList(5, 12, 8, 20, 3, 15, 1);
		long count = numbers.stream().filter(num -> num > 10).count();
		System.out.println(count);
	}
}
