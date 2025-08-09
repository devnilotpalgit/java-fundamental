package com.javacrashcourse.oop.polymorphism;

public class Compiletime {
    void doesSomething(){ //package private
        System.out.println("actually does something.");
    }
}
class Childclass extends Compiletime{
    @Override
    public void doesSomething() { //increasing visibility
        System.out.println("does nothing!!!");
    }
}

