package com.ems.oprations;

import java.util.Comparator;
import java.util.List;

import com.ems.entity.Employee;
import com.ems.interfaces.IEmployeeRetrive;

public class EmployeeRetrive implements IEmployeeRetrive {

	
	Employee employee = new Employee();
	private List<Employee> listEmployees = employee.getEmployee(); 
	
	@Override
	public void displayAllDetails() {
		listEmployees.stream().forEach(System.out::println);
	}

	@Override
	public void getEmployeeById(int id) {
		List<Employee> result =listEmployees.stream().filter(emp -> id == emp.getEmployee_id()).toList();
		if(!result.isEmpty()) System.out.println(result);
		else System.out.println("Employee not found !");
		
	}

	@Override
	public void highestSalaryEmployee() {
		Employee higestSalaryEmployee = listEmployees.stream().reduce((emp1 , emp2) ->  emp1.getEmployee_salary() > emp2.getEmployee_salary() ? emp1 : emp2).orElse(null);
		
		if(higestSalaryEmployee != null) System.out.println(higestSalaryEmployee);
		else System.out.println("NO EMPLOYEE FOUND !");
	}

	@Override
	public void sortBySalary() {
		List<Employee> result = listEmployees.stream().sorted(Comparator.comparingDouble(Employee::getEmployee_salary).reversed()).toList();
		for(Employee employees : result) System.out.println( "Employee Salary : "+ employees.getEmployee_salary() 
														  +"\nEmployee Name : "+ employees.getEmployee_name()
														  +"\nEmployee Department : "+employees.getEmployee_department()
														  +"\nEmployee Experience : "+employees.getEmployee_experience() +"\n");
		
		
	}

	@Override
	public void salaryGratherThen() {
		listEmployees.stream().filter(emp -> emp.getEmployee_salary() > 50000.00 ).forEach(System.out::println);
		
	}

}
