package com.javacrashcourse.oop.inheritance;

public class Student {
    private String department;
    private String course;
    Student(String department, String course){
        this.department = department;
        this.course = course;
    }
    void studentInfo(){
        System.out.println("department name is: " + department + " course name is: " + course);
    }

    //getter
    String getDepartment(){
        return department;
    }

    String getCourse(){
        return  course;
    }
}
