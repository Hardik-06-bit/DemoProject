package com.hardik.app.basic;

import java.util.Scanner;

public class Conditions1ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter age");
        int age = sc.nextInt();
        if(age>18){
            System.out.println("adult");
        }else{
            System.out.println("minor");
        }
    }
}
