package com.hardik.app.basic;

import java.util.Scanner;

public class Condition2SwitchBreak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter button");
        int button = sc.nextInt();

        switch(button){
            case 1 : System.out.println("namaste");
            break;
            case 2 : System.out.println("bonjour");
            break;
            case 3 : System.out.println("kem cho");
            break;
            default: System.out.println("invalid");
        }
    }
}
