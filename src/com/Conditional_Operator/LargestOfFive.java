package com.Conditional_Operator;

import java.util.Scanner;

public class LargestOfFive {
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
        int largest = a;
        largest = (b > largest) ? b : largest;
        largest = (c > largest) ? c : largest;
        largest = (d > largest) ? d : largest;
        largest = (e > largest) ? e : largest;
        System.out.println("Largest number is: " + largest);
        sc.close();
    }
}