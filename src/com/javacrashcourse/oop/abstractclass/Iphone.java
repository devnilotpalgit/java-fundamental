package com.javacrashcourse.oop.abstractclass;

public class Iphone extends Smartphone {
    void os(){
        System.out.println("i am using ios");
    }

    @Override
    void camera() {
        System.out.println("clicking better pictures");
    }
}
