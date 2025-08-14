package com.studentapp2;

public class Main {

	public static void main(String[] args) {
		System.out.println("************Student Management System****************");
		System.out.println("***************Welcome*************");
		Student s1;
		s1 = new Student("Kajal Talreja", 21, "S-11");
		s1.enrollCourse("Java");
		s1.enrollCourse("Java");
		s1.enrollCourse("C#");
		// System.out.println(s1);
		s1.printStudentInfo();

		Student s2 = new Student("Uday", 22, "S-12");
		s2.enrollCourse("Java");
		// System.out.println(s2);
		s2.printStudentInfo();

		Student s3 = new Student("Ritu", 23, "S-13");
		s3.enrollCourse("DevOps");
		// System.out.println(s3);
		s3.printStudentInfo();
	}
}