package com.loops;

import java.util.Scanner;

public class AlphaByNumberss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1-26): ");
        int n = sc.nextInt();
        if (n >= 1 && n <= 26) {
            char ch = (char) ('A' + n - 1);
            System.out.println(ch);
        } else {
            System.out.println("Invalid number");
        }
        sc.close();
    }
}