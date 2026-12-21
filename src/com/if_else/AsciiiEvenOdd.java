package com.if_else;

import java.util.Scanner;

public class AsciiiEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        int ascii = (int) ch;
        if (ascii % 2 == 0) {
            System.out.println("ASCII value of " + ch + " is " + ascii + ", which is Even");
        } else {
            System.out.println("ASCII value of " + ch + " is " + ascii + ", which is Odd");
        }
        sc.close();
    }
}
