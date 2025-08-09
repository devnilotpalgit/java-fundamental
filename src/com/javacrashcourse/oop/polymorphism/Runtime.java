package com.javacrashcourse.oop.polymorphism;

public class Runtime {
    int a = 2;
    int b = 6;
    int c = 5;

    //method overloading
    public int add(int num1, int num2) {
        return (num1 + num2);
    }

    public int add(){
        return (a*b*c);
    }

}
