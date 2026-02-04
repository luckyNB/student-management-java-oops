package com.student.app;

public class Main {
    public static void main(String[] args) {
        System.out.println("******************** Welcome to the Student Management Application! ******************** ");

        Student student1 = new Student("Alice", 120, "S1001");
        student1.enrollCourse("Mathematics");
        student1.enrollCourse("Physics");

        System.out.println(student1);
        student1.printStudentDetails();
    }
}
