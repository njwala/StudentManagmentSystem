package com.studentapp;

public class Main {

	public static void main(String[] args) {
		System.out.println("*************** Student Management System ***************");
		System.out.println("*************** Welcome ***************");
		
		Student student1;
		student1=new Student("Jimin Park",28,"S-1"); //student Id format- S-12345
		student1.enrollCourse("Java Programming");
		student1.enrollCourse("Python Programming");
		student1.enrollCourse("Java Programming");
		//System.out.println(student1);
        student1.printStudentInformation();
        
        
        
        Student student2=new Student("Alice Smith",22,"S-112");
        student2.enrollCourse("PHP Programming");
        //System.out.println(student2);
        student2.printStudentInformation();
        
        
        Student student3=new Student("Rapmon",30,"S-1897");
        student3.enrollCourse("DeveOps");
        student3.enrollCourse("Python Programming");
        //System.out.println(student3);
         student3.printStudentInformation();

	}

}
