package com.ems;

import java.util.Scanner;

import com.ems.exception.InvalidChoiceException;
import com.ems.interfaces.IEmployeeCreation;
import com.ems.interfaces.IEmployeeDeletion;
import com.ems.interfaces.IEmployeeRetrive;
import com.ems.oprations.EmployeeCreation;
import com.ems.oprations.EmployeeDeletion;
import com.ems.oprations.EmployeeRetrive;



public class EMSManuDriver {

	
	public static void main(String[] args) {
	  IEmployeeCreation employeeCration = new EmployeeCreation();
	  IEmployeeDeletion employeeDeletion = new EmployeeDeletion();
	  IEmployeeRetrive employeeRetrive = new EmployeeRetrive();
	  Scanner scanner = new Scanner(System.in);
			
			boolean flag = true;
			
			do {
				
				System.out.println("+-------------------------------------+");
				System.out.println("+     Employee Management System      +");
				System.out.println("+-------------------------------------+");
				System.out.println("+     1. Add Employee                 +");
				System.out.println("+     2. Search Employee              +");
				System.out.println("+     3. Delete EMployee              +");
				System.out.println("+     4. Exit                         +");
				System.out.println("+-------------------------------------+");
				System.out.println("  Enter Number :  ");
				int choice = scanner.nextInt();
								
				try {
					if(choice < 1 || choice > 4) {
						throw new InvalidChoiceException("Invalid Choice");
					}
			  	switch(choice) {
			  	case 1 :
			  	 	// employee creatation
			  		
				    System.out.println("ENTER EMPLOYEE NAME : ");
				    String empName = scanner.next();
				    
					System.out.println("ENTER EMPLOYEE DEPARTMENT : ");
					String empDepartment = scanner.next();
					
					System.out.println("ENTER EMPLOYEE SALARY : ");
					double empSalary = scanner.nextDouble();
					
					System.out.println("ENTER EMPLOYEE EXPRIENCE : ");
					int empExperience = scanner.nextInt();
					
					employeeCration.createEmployee(empName , empDepartment ,empSalary, empExperience);
					
					
					break;
					
			  	case 2 : // retrive employee
			  				System.out.println("===========================================================");
			  				System.out.println("\nGET DETAILS OF EMPLOYEES");
			  				System.out.println(" 1. DISPLAY ALL EMPLOYEES");
			  				System.out.println(" 2. FIND EMPLOYEE BY ID");
			  				System.out.println(" 3. FIND EMPLOYEE WITH HIGHEST SALARY");
			  				System.out.println(" 4. SORT EMPLOYEE  BY SALARY IN DESCENDING ORDER");
			  				System.out.println(" 5. DISPLAY ALL EMPLOYEES WHOSE SALARY GREATER THAN 50,000 ");
			  				System.out.println("===========================================================");
			  				System.out.println("SELECT OPTION");
			  				int searchChoice = scanner.nextInt();
			  				try {
								if(searchChoice < 1 || searchChoice > 5) {
									throw new InvalidChoiceException("Invalid Choice");
								}
			  				switch (searchChoice) {
							case 1: // display all details 
								employeeRetrive.displayAllDetails();
								break;
							
							case 2: // find by id
								System.out.println("ENTER EMPLOYEE ID : ");
								int empId = scanner.nextInt();
								employeeRetrive.getEmployeeById(empId);
								break;
							
							case 3: // highest salary
								employeeRetrive.highestSalaryEmployee();
								break;
							
							case 4:  // sort by salary
								employeeRetrive.sortBySalary();
								break;
							
							case 5: // salary > 50000
								employeeRetrive.salaryGratherThen();
								break;
							
							}
			  				}catch(InvalidChoiceException e) {
								System.out.println(e.getMessage());
								System.out.println();
							}	  				
			  				break;
			  							
			  	case 3 : //delete employee 
			  		System.out.println("ENTER EMPLOYEE ID : ");
					int empId = scanner.nextInt();
					employeeDeletion.deleteEmployee(empId);
			  			
					break;
			  	case 4:
			  		flag = false;
			  		System.out.println("Exit");
			  		break;
												
			   	}
			  	 	
				}catch(InvalidChoiceException e) {
					System.out.println(e.getMessage());
					System.out.println();
				}
				}while(flag);
	  
	  
	 
		
	}
}
