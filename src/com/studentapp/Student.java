package com.studentapp;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {
	private String name = null;
	private int age = 0;
	private String studentId = null;
	private List<String> courses = null;

	public Student(String name, int age, String studentId) {
		super();// calls the constructor of Object class
		if (validateAge(age) && validateName(name) && validateStudentID(studentId)) {
			this.name = name;
			this.age = age;
			this.studentId = studentId;
			courses = new ArrayList<String>();
		}
	}

	public void enrollCourse(String course) {
		if (validateCourseName(course)) {
			if (!courses.contains(course)) {
				courses.add(course);
				System.out.println(" Student is enrolled in " + course + " successfully.");
			} else {
				System.err.println(" Student is already enrolled in " + course + "  course.");
			}
		}
	}

	public void printStudentInformation() {
		System.out.println("================= Student Information ================");
		System.out.println("Student Name: " + name);
		System.out.println("Student age: " + age);
		System.out.println("Student ID:  " + studentId);
		System.out.println("Student Courses: " + courses);
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}

	// validation methods
	// instance vareiables must always be protected to prrevent illegal value
	// assignment
	public boolean validateAge(int age) {
		if (age >= 19 && age <= 35)
			return true;
		else {
			System.err.println("Invalid age! Student age must be between 19 and 35.");
			return false;
		}
	}

	public boolean validateName(String name) {
		// "jimin" Jimin JIMIN jiMin Park[surname]
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if (nameMatcher.matches())
			return true;
		else {
			System.err.println("Invalid name! Name should contain only alphabets and spaces.");
			return false;
		}
	}

	public boolean validateStudentID(String studentId) {
		String studentRegex = "^S-[0-9]+$"; // "s-\\d+$"
		Pattern studentPattern = Pattern.compile(studentRegex);
		Matcher studentIdMatcher = studentPattern.matcher(studentId);
		if (studentIdMatcher.matches())
			return true;
		else {
			System.err.println("Invalid Student ID! Student ID should start with 'S-' followed by digits.");
			return false;
		}
	}

	public boolean validateCourseName(String course) {
		if (course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("Python")
				|| course.equalsIgnoreCase("PHP") || course.equalsIgnoreCase("DeveOps")) {
			return true;
		} else {
			System.err.println(
					"Please enter a valid course name! Available courses are Java , Python , PHP .");
			return false;
		}
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public String getStudentId() {
		return studentId;
	}

	public List<String> getCourses() {
		return courses;
	}

}
