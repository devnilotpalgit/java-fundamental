package com.javacrashcourse.oop.encapsulation;

//Encapsulation is the OOP principle of:
//Hiding the internal details of a class (data)
//Controlling access to that data through methods (getters/setters)

//If you let other parts of the code directly modify your variables, it’s very easy to:
//Set invalid values
//Break object consistency
//Cause bugs that are hard to trace

public class Car {
    private int speed;

    //getter
    public int getSpeed(){
        return speed;
    }

    //setter
    public void setSpeed(int speed){
        if(speed>=0 && speed<=300){
            this.speed = speed;
        }else{
            System.out.println("invalid value for speed");
        }
    }
}
