package com.javacrashcourse.oop.interfaces;

public class Test {
    public static void main(String[] args) {
        Animal animal1;
        animal1 = new Tiger();
        animal1.makeSound();
        animal1.jungle(); // directly using the default method
        animal1 = new Cat();
        animal1.makeSound();
        animal1.jungle();
    }
}
