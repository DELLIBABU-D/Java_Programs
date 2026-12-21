package com.Conditional_Operator;

import java.util.Scanner;

public class SmallestOfFour {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        System.out.print("Enter third number: ");
        int c = sc.nextInt();
        System.out.print("Enter fourth number: ");
        int d = sc.nextInt();
        int smallest = a;
        smallest = (b < smallest) ? b : smallest;
        smallest = (c < smallest) ? c : smallest;
        smallest = (d < smallest) ? d : smallest;
        System.out.println("Smallest number is: " + smallest);
        sc.close();
    }
}