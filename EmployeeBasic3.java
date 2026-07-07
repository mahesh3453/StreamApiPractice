package com.nit.StreamAPI;

public class EmployeeBasic3 {
	private long empId;
	private String empName;
	private int age;
	private double salary;
	private String gender;
	private String department;
	private String city;
	private int joiningYear;
	
	public EmployeeBasic3(long empId, String empName, int age, double salary, String gender, String department,
			String city, int joiningYear) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.age = age;
		this.salary = salary;
		this.gender = gender;
		this.department = department;
		this.city = city;
		this.joiningYear = joiningYear;
	}

	public long getEmpId() {
		return empId;
	}

	public void setEmpId(long empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getJoiningYear() {
		return joiningYear;
	}

	public void setJoiningYear(int joiningYear) {
		this.joiningYear = joiningYear;
	}

	@Override
	public String toString() {
		return "EmpId: " + empId + "\nEmpName: " + empName + "\nAge: " + age + "\nSalary: " + salary
				+ "\nGender=" + gender + "\nDepartment=" + department + "\nCity=" + city + "\nJoiningYear="
				+ joiningYear + "\n";
	}
	
	
}
