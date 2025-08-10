package com.javacrashcourse.oop.abstractclass;

public class Test {
    public static void main(String[] args) {
        Smartphone smartphone = new Android();
        smartphone.os();
        smartphone.camera();
        smartphone = new Iphone();
        smartphone.os();
        smartphone.camera();
    }
}
