package com.javacrashcourse.oop.polymorphism;

public class Test {
    public static void main(String[] args) {
        Runtime r1 = new Runtime();
        System.out.println(r1.add(10, 20)); // java forces to pass parameters so it updates the values
        System.out.println(r1.add()); // uses default values

        Compiletime c1 = new Childclass();
        c1.doesSomething();
    }
}
