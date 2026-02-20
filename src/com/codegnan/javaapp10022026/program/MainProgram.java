package com.codegnan.javaapp10022026.program;
import com.codegnan.javaapp10022026.employee.Employee;

public class MainProgram {
	public static void main(String args[]) {
		
		Employee employee=new Employee(101,"Madhukumar","Eerla","eerlamadhukumar@gmail.com","09-08-2003","9987797329");
		//Employee employee1=new Employee(102,"Praveen kumar","eerlamadhukumar@gmail.com");
		//Employee employee2=new Employee(103,"Praveen kumar");
		
		/*
		//Either we can set by constructors or set methods and get it by get methods
		//calling set methods to set values using methods 
		//Employee employee=new Employee();
		employee.setEmployeeId(101);
		employee.setFirstName("Madhukumar");
		employee.setSecName("Eerla");
		employee.setEmail("eerlamadhukumar@gmail.com");
		employee.setDateofjoin("24/02/2023");
		*/
		
		//calling Get methods to read or get values using methods
		int empid=employee.getEmployeeId();
		System.out.println("Employee Id : "+empid);
		
		String fname=employee.getFirstName();
		System.out.println("First Name : "+fname);
		
		String sname=employee.getSecName();
		System.out.println("Second Name : "+sname);
		
		String email=employee.getEmail();
		System.out.println("Email : "+email);
		
		String joindate=employee.getDateofjoin();
		System.out.println("Employee Id : "+joindate);
	}
}
