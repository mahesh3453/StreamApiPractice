package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Task55 {
	public static void main(String[] args) {
		//Sort by department then salary.
		List<EmployeeBasic3> employees = Arrays.asList(
				  new EmployeeBasic3(1, "Vinoth", 25, 35000, "Male", "IT", "Chennai", 2020),
				  new EmployeeBasic3(2, "Anitha", 28, 45000, "Female", "HR", "Bangalore", 2019),
				  new EmployeeBasic3(3, "Karthik", 30, 55000, "Male", "Finance", "Hyderabad", 2018),
				  new EmployeeBasic3(4, "Priya", 27, 40000, "Female", "IT", "Pune", 2021),
				  new EmployeeBasic3(5, "Arun", 35, 75000, "Male", "Admin", "Mumbai", 2015),
				  new EmployeeBasic3(6, "Sneha", 29, 50000, "Female", "Testing", "Chennai", 2017),
				  new EmployeeBasic3(7, "Rahul", 32, 65000, "Male", "IT", "Delhi", 2016),
				  new EmployeeBasic3(8, "Divya", 26, 38000, "Female", "Support", "Coimbatore", 2022),
				  new EmployeeBasic3(9, "Suresh", 31, 60000, "Male", "Finance", "Bangalore", 2014),
				  new EmployeeBasic3(10, "Meena", 24, 32000, "Female", "HR", "Madurai", 2023),
				  new EmployeeBasic3(11, "Lokesh", 29, 52000, "Male", "Testing", "Hyderabad", 2019),
				  new EmployeeBasic3(12, "Keerthi", 33, 70000, "Female", "Management", "Chennai", 2013),
				  new EmployeeBasic3(13, "Vignesh", 27, 41000, "Male", "Support", "Salem", 2021),
				  new EmployeeBasic3(14, "Pooja", 30, 58000, "Female", "IT", "Mumbai", 2018),
				  new EmployeeBasic3(15, "Naveen", 34, 80000, "Male", "Management", "Bangalore", 2012)
				);
		List<EmployeeBasic3> sortedByNameAndSalary = employees.stream().
				sorted(Comparator.comparing(e -> ((EmployeeBasic3) e).getDepartment()).thenComparingDouble(e -> ((EmployeeBasic3) e).getSalary())).
				collect(Collectors.toList());
		System.out.println(sortedByNameAndSalary);
	}
}
