package com.amar.challenge.day16;

public class ExceptionHandlingApp {
    public static int divide(int a,int b) {
        if (b==0) throw new IllegalArgumentException("Cannot divide by zero");
        return a/b;
    }
    public static void main(String[] args) {
        for (int divisor : new int[]{2,0}) {
            try {
                System.out.println("Result: "+divide(10,divisor));
            } catch (IllegalArgumentException e) {
                System.out.println("Error: "+e.getMessage());
            } finally {
                System.out.println("Operation finished");
            }
        }
    }
}
