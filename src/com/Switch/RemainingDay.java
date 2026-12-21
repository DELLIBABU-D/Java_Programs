package com.Switch;

import java.util.Scanner;

public class RemainingDay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day number (1-7): ");
        int day = sc.nextInt();
        switch (day) {
            case 1:
                System.out.print("S,");
            case 2:
                System.out.print("M,");
            case 3:
                System.out.print("T,");
            case 4:
                System.out.print("W,");
            case 5:
                System.out.print("T,");
            case 6:
                System.out.print("F,");
            case 7:
                System.out.println("S");
                break;
            default:
                System.out.println("Invalid day number");
        }
        sc.close();
    }
}
