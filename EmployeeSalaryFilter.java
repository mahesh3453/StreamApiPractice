package com.nit.StreamAPI;

//import java.util.ArrayList;

public class EmployeeSalaryFilter {
	public static void main(String[] args) {
		//ArrayList<Employee> empList = new ArrayList<>();
//		empList.add(new Employee(1, "Jhon", 40000));
//		empList.add(new Employee(2, "Mahesh", 55000));
//		empList.add(new Employee(3, "Amit", 30000));
//		empList.add(new Employee(4, "Sneha", 45000));
//		empList.add(new Employee(5, "Rohit", 60000));
//		empList.add(new Employee(6, "Pooja", 35000));
//		empList.add(new Employee(7, "Karan", 70000));
//		empList.add(new Employee(8, "Neha", 48000));
//		empList.add(new Employee(9, "Vikas", 52000));
//		empList.add(new Employee(10, "Anjali", 39000));
//		empList.add(new Employee(11, "Manish", 61000));
//		empList.add(new Employee(12, "Priya", 33000));
		
		//empList.stream().filter(emp -> emp.sal() >= 50000).forEach(e1 -> System.out.println(e1.name()));
	}
}

record Employee1 (int empId,String name,double sal) {
	
}
