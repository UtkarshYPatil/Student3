package com.course.model;

public class Student {
    private String rollNo;
    private String name;
    private String course;
    private String status;

    public Student(String rollNo, String name, String course, String status) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.status = status;
    }

    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public String getStatus() { return status; }
}
