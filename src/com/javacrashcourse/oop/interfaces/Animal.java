package com.javacrashcourse.oop.interfaces;

public interface Animal {
    default void jungle(){
        System.out.println("i am found in jungle.");
    } // implementing/overriding this default method in classes is optional, introduced in java 8, so that we can add new methods later without breaking all the classes which implements it
    void makeSound();
}
