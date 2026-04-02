package com.mphasis.firstspringapp.service;

public class StudentService {
	private String studentid;
	private String name;
	private String grade;

	public String getStudentid() {
		return studentid;
	}

	public void setStudentid(String studentid) {
		this.studentid = studentid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getGrade() {
		return grade;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	public void display() {
		System.out.println(studentid);
		System.out.println(name);
		System.out.println(grade);
	}

}
