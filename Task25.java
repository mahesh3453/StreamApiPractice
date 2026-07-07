package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Task25 {
	public static void main(String[] args) {
		//Find second highest salary
		List<Employee> employees = Arrays.asList(
			    new Employee("Amit", "SDE", 100000.0),
			    new Employee("Riya", "HR", 80000.0),
			    new Employee("Karan", "Finance", 90000.0),
			    new Employee("Neha", "SDE", 120000.0),
			    new Employee("Rahul", "HR", 75000.0),
			    new Employee("Vedant", "SDE", 130000.0),
			    new Employee("Yash", "HR", 79000.0)
			);
		Double secondHighestSalary = employees.stream().
				map(emp -> emp.salary).
				distinct().
				sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow();
		
		System.out.println(secondHighestSalary);
				
	}
}
