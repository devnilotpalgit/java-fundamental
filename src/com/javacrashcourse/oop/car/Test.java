package com.javacrashcourse.oop.car;

public class Test {
    public static void main(String[] args) {
        Car maruti = new Car("GT2026"); //the new keyword allocates memory during runtime, maruti the reference variable for the object is stored in stack during compile time
        maruti.name = "Swift Dezire";
        maruti.speed = 120;
        maruti.color = "Red";
        maruti.drive();
    }
}
