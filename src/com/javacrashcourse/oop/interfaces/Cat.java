package com.javacrashcourse.oop.interfaces;

public class Cat implements Animal {
    public void makeSound(){
        System.out.println("Cat meows!");
    }

    @Override
    public void jungle() {
        Animal.super.jungle(); // calls interface's implementation of default method
        System.out.println("I am a house cat.");
    }
}
