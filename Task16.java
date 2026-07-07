package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Task16 {
	public static void main(String[] args) {
		//Sort employees by salary
		List<Employee2> employees = Arrays.asList(
			    new Employee2("Amit", 100000),
			    new Employee2("Riya", 80000),
			    new Employee2("Karan", 90000)
			);
		
		List<Employee2> sortedBySalary = employees.stream().
				sorted(Comparator.comparingDouble(emp -> emp.salary)).collect(Collectors.toList());
		System.out.println(sortedBySalary);
	}
}

class Employee2 {
    String name;
    double salary;
    Employee2(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    
	@Override
	public String toString() {
		return "Name=" + name + ", Salary=" + salary;
	} 
}