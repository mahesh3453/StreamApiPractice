package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task13 {
	public static void main(String[] args) {
		//Group employees by department
		List<Employee> employees = Arrays.asList(
			    new Employee("Sarvesh", "SDE",80000),
			    new Employee("Sonali", "HR",90000),
			    new Employee("Barvesh", "SDE",76100),
			    new Employee("Kavesh", "Finance",89547),
			    new Employee("Moresh", "HR",78965),
			    new Employee("Paramesh", "SDE",78521)
			);
		
		Map<String,Long> map = employees.stream().
				collect(Collectors.groupingBy(emp -> emp.dept,Collectors.counting()));
		System.out.println(map);
	}
}