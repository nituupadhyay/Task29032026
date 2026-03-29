package task29032026;

import java.util.Scanner;

public class Employee implements Taxable{
	private int empId;
	private String name;
	private double salary;
	
	public Employee() {
		super();
	}

	public Employee(int empId, String name, double salary) {
		super();
		this.empId = empId;
		this.name = name;
		this.salary = salary;
	}
	
	@Override
	public void calTax(double income) {
		// TODO Auto-generated method stub
		double tax = income * incomeTax;
		 System.out.println("Tax = " + tax);
	}

	
}
