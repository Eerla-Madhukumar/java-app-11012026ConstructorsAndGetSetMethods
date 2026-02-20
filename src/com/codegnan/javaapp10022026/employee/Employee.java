package com.codegnan.javaapp10022026.employee;

public class Employee{
	
	private int employeeId;
	private String firstName;
	private String secName;
	private String email;
	private String dateofjoin;
	private String mobileNum;
	
public Employee() {
	
}
//Constructors used to store the Global variables
public Employee(int employeeId, String firstName, String secName, String email, String dateofjoin, String mobileNum) {
	super();
	this.employeeId = employeeId;
	this.firstName = firstName;
	this.secName = secName;
	this.email = email;
	this.dateofjoin = dateofjoin;
	this.mobileNum = mobileNum;
}
//multiple constructor using sane name havig different parameters 
//comes under constructor overloading
public Employee(int employeeId, String firstName, String secName) {
	super();
	this.employeeId = employeeId;
	this.firstName = firstName;
	this.secName = secName;
}

public Employee(int employeeId, String firstName) {
	super();
	this.employeeId = employeeId;
	this.firstName = firstName;
}
//methods used to Read global variable which are secured with Private
//Getters used to Read the values
public int getEmployeeId() {
	return employeeId;
}
public String getFirstName() {
	return firstName;
}
public String getSecName() {
	return secName;
}
public String getEmail() {
	return email;
}
public String getDateofjoin() {
	return dateofjoin;
}
public String getMobileNum() {
	return mobileNum;
}

//methods used to store global variable which are secured with Private
//Setters used to store the values
public void setEmployeeId(int employeeId) {
	this.employeeId = employeeId;
}
public void setFirstName(String firstName) {
	this.firstName = firstName;
}
public void setSecName(String secName) {
	this.secName = secName;
}
public void setEmail(String email) {
	this.email = email;
}
public void setDateofjoin(String dateofjoin) {
	this.dateofjoin = dateofjoin;
}
public void setMobileNum(String mobileNum) {
	this.mobileNum = mobileNum;
}
}
