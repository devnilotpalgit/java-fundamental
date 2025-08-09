package com.javacrashcourse.arrays;
import java.util.Scanner;
public class Test {
 public static void main(String[] args){
     Scanner sc = new Scanner(System.in);

    //recommended style of array
     int num = sc.nextInt();
     int[] arr = new int[num];

     for(int i=0; i<num; i++){
         arr[i] = sc.nextInt();
     }

     for(int i=0; i<num; i++){
         System.out.println(arr[i]);
     }
 }
}
