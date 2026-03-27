package org.example;

public class Circle {
    static void main(String[] args) {
        System.out.println(getCircleSquare(12));
    }

    public static double getCircleSquare(int radius) {
        return Math.PI * Math.pow(radius, 2);
    }
}
