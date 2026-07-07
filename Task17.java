package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Task17 {
	public static void main(String[] args) {
		//Sort employees by salary
		List<Employee> employees = Arrays.asList(
			    new Employee("Sarvesh", "SDE",80000),
			    new Employee("Sonali", "HR",90000),
			    new Employee("Barvesh", "SDE",70000),
			    new Employee("Kavesh", "Finance",85500),
			    new Employee("Moresh", "HR",78000),
			    new Employee("Paramesh", "SDE",78500)
			);
		
		List<Employee> sortedByMultipleFields = employees.stream()
			    .sorted(
			        Comparator.<Employee, String>comparing(e -> e.dept)
			                  .thenComparingDouble(e -> e.salary)
			    )
			    .collect(Collectors.toList());
		System.out.println(sortedByMultipleFields);
	}
}