package org.example;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Scan {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Введите длину стороны a: ");
        int a = sc.nextInt();
        System.out.println("Введите длину стороны b: ");
        int b = sc.nextInt();
        System.out.println("Введите длину стороны c: ");
        int c = sc.nextInt();

        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Ошибка: Длина стороны должна быть больше нуля!");
        }

        if (a == b & b == c) {
            System.out.println("Треугольник равносторонний");
        } else if (a == b || b == c || a == c) {
            System.out.println("Треугольник равнобедренный");
        } else {
            System.out.println("Треугольник обычный");
        }

        sc.close();
    }
}
