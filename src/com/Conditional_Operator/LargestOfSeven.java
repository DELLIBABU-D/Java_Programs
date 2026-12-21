package com.Conditional_Operator;

import java.util.Scanner;

public class LargestOfSeven {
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
        int largest = a;
        largest = (b > largest) ? b : largest;
        largest = (c > largest) ? c : largest;
        largest = (d > largest) ? d : largest;
        largest = (e > largest) ? e : largest;
        largest = (f > largest) ? f : largest;
        largest = (g > largest) ? g : largest;
        System.out.println("Largest number is: " + largest);
        sc.close();
    }
}
