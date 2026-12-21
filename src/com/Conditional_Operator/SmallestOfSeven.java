package com.Conditional_Operator;

import java.util.Scanner;

public class SmallestOfSeven {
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
        System.out.print("Enter fifth number: ");
        int e = sc.nextInt();
        System.out.print("Enter sixth number: ");
        int f = sc.nextInt();
        System.out.print("Enter seventh number: ");
        int g = sc.nextInt();
        int smallest = a;
        smallest = (b < smallest) ? b : smallest;
        smallest = (c < smallest) ? c : smallest;
        smallest = (d < smallest) ? d : smallest;
        smallest = (e < smallest) ? e : smallest;
        smallest = (f < smallest) ? f : smallest;
        smallest = (g < smallest) ? g : smallest;
        System.out.println("Smallest number is: " + smallest);
        sc.close();
    }
}