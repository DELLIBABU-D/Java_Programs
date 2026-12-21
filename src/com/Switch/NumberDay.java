package com.Switch;
import java.util.Scanner;

public class NumberDay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter day name: ");
        String day = sc.next().toUpperCase();
        switch (day) {
            case "SUNDAY":
                System.out.println(1);
                break;
            case "MONDAY":
                System.out.println(2);
                break;
            case "TUESDAY":
                System.out.println(3);
                break;
            case "WEDNESDAY":
                System.out.println(4);
                break;
            case "THURSDAY":
                System.out.println(5);
                break;
            case "FRIDAY":
                System.out.println(6);
                break;
            case "SATURDAY":
                System.out.println(7);
                break;
            default:
                System.out.println("Invalid day name");
        }
        sc.close();
    }
}