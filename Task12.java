package com.nit.StreamAPI;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Task12 {
	public static void main(String[] args) {
		//Group employees by department
		List<Employee> employees = Arrays.asList(
			    new Employee("Sarvesh", "SDE",80000),
			    new Employee("Sonali", "HR",90000),
			    new Employee("Barvesh", "SDE",70000),
			    new Employee("Kavesh", "Finance",85500),
			    new Employee("Moresh", "HR",78000),
			    new Employee("Paramesh", "SDE",78500)
			);
		
		Map<String,List<Employee>> map = employees.stream()
				.collect(Collectors.groupingBy(emp -> emp.dept));
		System.out.println(map);
	}
}

class Employee {
    String name;
    String dept;
    double salary;
    Employee(String name, String dept,double salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }
    
    @Override
    public String toString() {
    	return "Name "+name+"\nSalary: "+salary+"\nDept: "+dept+"\n";
    }
}