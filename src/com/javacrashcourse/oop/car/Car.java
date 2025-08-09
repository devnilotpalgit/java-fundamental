package com.javacrashcourse.oop.car;

public class Car {
    String name;
    int speed;
    String color;
    String serialno;
    void  drive(){
        System.out.println("your car is: " +name+ " top speed is: " +speed+ " color is: " +color);
    }
    Car(String serialno){
        this.serialno = serialno;
    }
}
