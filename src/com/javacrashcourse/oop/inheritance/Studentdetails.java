package com.javacrashcourse.oop.inheritance;

public class Studentdetails extends Student {
        public String specialization;

        Studentdetails(String department, String course, String specialization){
            super(department, course);
        }
        @Override
        void studentInfo() {
            System.out.println("department name is: " + getDepartment() + " course name is: " + getCourse() + " specialization in: " +specialization);
        }
    }

