package org.example;

public class Maths {
    static void main() {
        int a, b = 1, c = 1;
         a = b + c;

         int i = 2;
         i += i++ + ++i; // i = i + i++ + ++i = 2 + 2 + 4

        System.out.println(i); // i = 8
    }
}
