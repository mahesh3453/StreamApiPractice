package com.nit.StreamAPI;

import java.util.List;
import java.util.stream.Collectors;

public class Task61 {
	public static void main(String[] args) {
		/*
		 * Input: List<Integer> = [123, 456, 789]
		 * Task: Return List<Integer> containing sum of digits for each number
		 * */
		
		List<Integer> numbers = List.of(123,456,789);
		
		List<Integer> sumOfDigits = numbers.stream().
				map(num -> String.valueOf(Math.abs(num)).chars().map(Character::getNumericValue).sum()).
				collect(Collectors.toList());
		
		System.out.println(sumOfDigits);
				
	}
}
