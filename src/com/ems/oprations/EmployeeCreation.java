package com.ems.oprations;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.ems.entity.Employee;
import com.ems.interfaces.IEmployeeCreation;

public class EmployeeCreation implements IEmployeeCreation{
	

	
	Employee employee = new Employee();
	private static int id = 0;
	private int idGenration(int id) {
		return ++id;
	}
	
	@Override
	public void createEmployee(String  name ,String department ,double salary ,int exprience) {
	   List<Employee> employeeCreation = employee.getEmployee();
	   id = idGenration(id);
	   employeeCreation.add(new Employee(id , name , department , salary , exprience));	   
	   employee.setEmployee(employeeCreation);
		System.out.println("Employee Created Successfully !");
		
	}
	

}
