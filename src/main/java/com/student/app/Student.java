package com.student.app;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Student {

    private String name;
    private int age;
    private String studentId;
    private List<String> courses;

    public Student(String name, int age, String studentId) {
        super();
        if (!validateAge(age) && !validateName(name) && !validateStudentId(studentId)) {
            throw new IllegalArgumentException("Invalid Age for Student: " + age);
        }
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this.courses = new ArrayList<String>();
    }

    private boolean validateStudentId(String studentId) {
            String studentIdRegex = "S-\\d+$";
            Pattern pattern = Pattern.compile(studentIdRegex);
            Matcher matcher = pattern.matcher(studentId);
            if (matcher.matches()) {
                return true;
            } else {
                System.err.println("Invalid Student ID for Student and it should start with 'S' followed by digits");
            }
        return false;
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

    boolean validateName(String name) {
        String nameRegex = "^[a-zA-Z\\s]+$";
        Pattern pattern = Pattern.compile(nameRegex);
        Matcher matcher = pattern.matcher(name);

        if (matcher.matches()) {
            return true;
        } else {
            System.err.println("Invalid Name for Student and it should only contain alphabets and spaces");
            return false;
        }
    }
}
