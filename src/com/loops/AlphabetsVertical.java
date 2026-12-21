package com.loops;


public class AlphabetsVertical{
    public static void main(String[] args) {
        for (char ch = 'a'; ch <= 'z'; ch++) {
            System.out.println(ch + " " + (char) (ch - 32));
        }
    }
}