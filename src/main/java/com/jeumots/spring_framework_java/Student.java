package com.jeumots.spring_framework_java;


public class Student {
	
	private int rollNo;
	private String sName;
	private int age;
	private Computer comp;
	
	
	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getsName() {
		return sName;
	}

	public void setsName(String sName) {
		this.sName = sName;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Computer getComp() {
		return comp;
	}

	public void setComp(Computer comp) {
		this.comp = comp;
	}

	
	
	public Student() {
		System.out.println("No args called");
		
	}
	
	public Student(int rollNo, String sName, int age, Computer comp) {
		System.out.println("Parameterized called");
		this.rollNo = rollNo;
		this.sName = sName;
		this.age = age;
		this.comp = comp;
	}
	
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", sName=" + sName + ", age=" + age + ", comp=" + comp + "]";
	}

	
	

}
