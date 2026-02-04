package com.student.app;

import java.util.ArrayList;
import java.util.List;

public class Student {

    private String name;
    private int age;
    private String studentId;
    private List<String> courses;

    public Student(String name, int age, String studentId) {
        super();
        if (validateAge(age)) {
            this.name = name;
            this.age = age;
            this.studentId = studentId;
            courses = new ArrayList<String>();
        }
    }

    public void enrollCourse(String course) {
        courses.add(course);
        System.out.println(name + " has enrolled in " + course);
    }

    public void printStudentDetails() {
        System.out.println("--- Student Details ---");
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Enrolled Courses: " + String.join(", ", courses));
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", studentId='" + studentId + '\'' +
                ", courses=" + courses +
                '}';
    }

    boolean validateAge(int age) {
        if (age >= 19 && age <= 35) {
            return true;
        } else {
            System.err.println("Invalid Age for Student");
            return false;
        }
    }
}
