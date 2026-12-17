package com.jstl.model;

public class Student {
    private int rollNo;
    private String name;
    private String course;
    private int marks;

    public Student(int rollNo, String name, String course, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public int getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getMarks() { return marks; }
}
