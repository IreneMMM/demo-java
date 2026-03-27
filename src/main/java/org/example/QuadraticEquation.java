package org.example;

public class QuadraticEquation {
    static void main(String[] args) {
        int a, b, c;
        a = Integer.parseInt(args[0]);
        b = Integer.parseInt(args[1]);
        c = Integer.parseInt(args[2]);

        int D = b * b - 4 * a * c;

        if(D > 0) {
            double x1 = (-b + Math.sqrt(D)) / (2 * a);
            double x2 = (-b - Math.sqrt(D)) / (2 * a);
            System.out.println("x1 = " + x1 + ", x2 = " + x2);
        } else if (D == 0) {
            double x = (double) -b / (2 * a);
            System.out.println("Корень x = " + x);
        } else {
            System.out.println("Корней нет");
        }
    }
}
