package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FilterEvenNumbers {
	public static void main(String[] args) {
		List<Integer> list = Arrays.asList(10,20,30,40,27,21,5,7,5,50);
		list.stream().filter(num -> num%2==0).forEach(System.out::println);
		System.out.println();
		//Fetch all the unique odd numbers from the given list
		
		List<Integer> listOfNumbers = Arrays.asList(1,2,3,7,4,5,6,8,9,10,11,3,5);
		
		Set<Integer> uniqueList = listOfNumbers.stream().filter(num -> num %2 != 0).collect(Collectors.toSet());
		uniqueList.forEach(System.out::println);
	}
}
