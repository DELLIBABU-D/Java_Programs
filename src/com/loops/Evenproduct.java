package com.loops;


import java.util.Scanner;

public class Evenproduct {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt(), n = sc.nextInt();
        long prod = 1;
        for (int i = m; i <= n; i++) {
            if (i % 2 == 0) prod *= i;
        }
        System.out.println(prod);
    }
}