package com.loops;


public class AlphaWithNumbers {
    public static void main(String[] args) {
        int num = 1;
        for (char ch = 'A'; ch <= 'Z'; ch++) {
            System.out.println(ch + " " + num);
            num++;
        }
    }
}