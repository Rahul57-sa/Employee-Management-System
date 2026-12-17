package com.ems.entity;

import java.util.ArrayList;
import java.util.List;

public class Employee {
	private int employee_id;
	private String employee_name;
	private String employee_department;
	private double employee_salary;
	
	// experience in years
	private int employee_experience;

	private  static List<Employee> employee = new ArrayList<>();
	
	public int getEmployee_id() {
		return employee_id;
	}

	public void setEmployee_id(int employee_id) {
		this.employee_id = employee_id;
	}

	public String getEmployee_name() {
		return employee_name;
	}

	public void setEmployee_name(String employee_name) {
		this.employee_name = employee_name;
	}

	public String getEmployee_department() {
		return employee_department;
	}

	public void setEmployee_department(String employee_department) {
		this.employee_department = employee_department;
	}

	public double getEmployee_salary() {
		return employee_salary;
	}

	public void setEmployee_salary(double employee_salary) {
		this.employee_salary = employee_salary;
	}

	public int getEmployee_experience() {
		return employee_experience;
	}

	public void setEmployee_experience(int employee_experience) {
		this.employee_experience = employee_experience;
	}
	
	
	public List<Employee> getEmployee() {
		return employee;
	}

	public void setEmployee(List<Employee> employee) {
		this.employee = employee;
		
	}

	public Employee(int employee_id, String employee_name, String employee_department, double employee_salary,
			int employee_experience) {
		super();
		this.employee_id = employee_id;
		this.employee_name = employee_name;
		this.employee_department = employee_department;
		this.employee_salary = employee_salary;
		this.employee_experience = employee_experience;
	}

	public Employee() {}
	@Override
	public String toString() {
		return "Employee [employee_id=" + employee_id + ", employee_name=" + employee_name + ", employee_department="
				+ employee_department + ", employee_salary=" + employee_salary + ", employee_experience="
				+ employee_experience + "]";
	}

	
}
