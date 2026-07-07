package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Task26 {
	public static void main(String[] args) {
		//Find max sal per dept
		List<Employee> employees = Arrays.asList(
			    new Employee("Amit", "SDE", 100000.0),
			    new Employee("Riya", "HR", 80000.0),
			    new Employee("Karan", "Finance", 90000.0),
			    new Employee("Neha", "SDE", 120000.0),
			    new Employee("Rahul", "HR", 75000.0),
			    new Employee("Vedant", "SDE", 130000.0),
			    new Employee("Yash", "HR", 79000.0)
			);
		
		Map<String,Optional<Employee>> map = employees.stream().
				collect(Collectors.groupingBy(emp -> emp.dept,Collectors.maxBy(Comparator.comparing(e -> e.salary))));
		System.out.println(map);
	}
}
