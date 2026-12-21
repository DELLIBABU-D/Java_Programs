package com.loops;

import java.util.Scanner;

public class Product_M_N {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter M: ");
        int m = sc.nextInt();
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        long product = 1;
        for (int i = m; i <= n; i++) {
            product = product * i;
        }
        System.out.println("Product is: " + product);
        sc.close();
    }
}