package com.ems.oprations;

import java.util.List;
import java.util.ListIterator;

import com.ems.entity.Employee;
import com.ems.interfaces.IEmployeeDeletion;

public class EmployeeDeletion implements IEmployeeDeletion{
	
	Employee employee = new Employee();
	@Override
	public void deleteEmployee(int id) {
		boolean isAvaliable = false;
		List<Employee> employeeDeletion = employee.getEmployee();
	
		Employee employeeObject = null;
		ListIterator<Employee> ltEmployee = employeeDeletion.listIterator();
		int removeWithId = id;
	
		while(ltEmployee.hasNext()) {
			Employee match = ltEmployee.next();
			if(match.getEmployee_id() == removeWithId) {
				ltEmployee.remove();
				employee.setEmployee(employeeDeletion);
				System.out.println("Employee Removed Successfully !");
				isAvaliable = true;
				break;
			}
		}
		
		if(!isAvaliable) System.err.println("Employee ID : " + removeWithId + " is not Present");
		
	}
}
