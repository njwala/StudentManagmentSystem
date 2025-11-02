package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main2 {

	private static List<Student> listOfStudents;

	public static void main(String[] args) {
		System.out.println("*************** Student Management System ***************");
		listOfStudents = new ArrayList<>();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("*************** Welcome ***************");

			System.out.println("================== Select an option ===========================");
			System.out.println("1. Enroll Student");
			System.out.println("2. Find Student by studentID");
			System.out.println("3. List all Students");
			System.out.println("4. Find Student in sorted list by name");
			System.out.println("5. Delete Student by studentID");
			System.out.println("6. Exit");
			int option = sc.nextInt();

			switch (option) {
			case 1:
				enrollStudent(sc);
				break;
			case 2:
				findStudentById(sc);
				break;
			case 3:
				printAllStudents();
				break;
			case 4:
				sortByName();
				break;
			case 5:
				deleteStudentById(sc);
				break;
			case 6:
				exit();
				break;

			default:
				System.out.println("Invalid option selected");

			}
		}
	}
	private static void exit() {
		System.exit(0);
	}

	private static void findStudentById(Scanner sc) {
		Student studentFound=null;// local variable- never initialized implicitly
		System.out.println("Enter student ID to search:");
		String studentId = sc.next();

		try {
			studentFound = listOfStudents.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
					.orElseThrow(() -> new RuntimeException("Student with ID " + studentId + " not found"));
		 }catch (RuntimeException e) {
			System.err.println("Student with ID " + studentId + " not found");
		    }
		studentFound.printStudentInformation();
	  }

	private static void printAllStudents() {
		if (listOfStudents.size() > 0) {
			System.out.println("*************** All Students Information ***************");
			for (Student student : listOfStudents) {
				student.printStudentInformation();
			}
		} else {
			System.err.println("No students enrolled yet");
		}
	}

	private static void enrollStudent(Scanner sc) {
		System.out.println("Enter student name:");
		String studentName = sc.next();

		System.out.println("Enter student age:");
		int studentAge = sc.nextInt();

		System.out.println("Enter student Id:");
		String studentId = sc.next();

		Student newStudent = new Student(studentName, studentAge, studentId);
		listOfStudents.add(newStudent);
		while (true) {
			System.out.println("Enter course for the student to be enrolled in:  .....type Done to exit");
			String studentCourse = sc.next();
			System.out.println("Student enrolled successfully");
			if (studentCourse.equalsIgnoreCase("Done")) {
				break;
			}

			newStudent.enrollCourse(studentCourse);
		}

		newStudent.printStudentInformation();
	}

	private static void sortByName() {
		Comparator<Student> studentNameComparator = (o1, o2) -> o1.getName().compareTo(o2.getName());
//				  
//				  new Comparator<Student>() {
//			  @Override
//			  public int compare(Student o1,Student o2) {
//				  return o1.getName().compareTo(o2.getName());
//			  }
//		  };
		Collections.sort(listOfStudents, studentNameComparator);
		 printAllStudents();
	}

	private static void deleteStudentById(Scanner sc) {
		System.out.println("Enter student ID to delete:");
		String studentId=sc.next();
		for (Student student : listOfStudents) {
			if (student.getStudentId().equalsIgnoreCase(studentId)) {
				listOfStudents.remove(student);
				System.out.println("Student removed successfully");
				break;
			}
		}
	}

//	public static Student findStudentById(String studentId) {
//		// Student result;//local variable- never initialized implicitly
//		Student result = null;// explicitly initialized
//
//		try {
//			result = listOfStudents.stream().filter(x -> x.getStudentId().equalsIgnoreCase(studentId)).findFirst()
//					.orElseThrow(() -> new RuntimeException("Student with ID " + studentId + " not found"));
//		} catch (RuntimeException e) {
//			System.err.println("Student with ID " + studentId + " not found");
//		}
//		return result;
//	}

}
