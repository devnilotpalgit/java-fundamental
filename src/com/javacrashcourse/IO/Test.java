package com.javacrashcourse.IO;
import java.util.Scanner;

public class Test {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        // eg : takes the user input 4 2 \n, nextInt stops at 2 but the \n generated from pressing enter remains.
        System.out.println(num);
        sc.nextLine(); //consumes the \n stored in buffer otherwise the new string will get " "(empty string)

        String line = sc.nextLine();
        System.out.println(line);
    }
}
