package com.javacrashcourse.controlflow;
import java.util.Scanner;

public class Test {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a digit: ");
        int num = sc.nextInt();
        String isEven = num % 2 == 0 ? "True" : "False";
        System.out.println(isEven);
    }
}
