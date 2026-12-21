package com.if_else;

import java.util.Scanner;

public class LastDigitFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int last = n % 10;
        if (last == 5) {
            System.out.println("Last digit is 5");
        } else {
            System.out.println("Last digit is not 5");
        }
        sc.close();
    }
}
