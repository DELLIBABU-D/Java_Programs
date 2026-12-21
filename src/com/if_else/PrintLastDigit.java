package com.if_else;

import java.util.Scanner;

public class PrintLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int last = n % 10;
        System.out.println("Last digit is: " + last);
        sc.close();
    }
}