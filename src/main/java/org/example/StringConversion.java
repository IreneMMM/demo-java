package org.example;

public class StringConversion {
    static void main(String[] args) {
        String age = "36";
        String temp = "36.6";

        int x;
        double y;

        x = Integer.parseInt(age); //преобразование строки в int
        y = Double.parseDouble(temp); //преобразование строки в double

        System.out.println(x);
        System.out.println(y);

        age = String.valueOf(x + 1); //преобразование int в строку
        temp = String.valueOf(y + 1); //преобразование double в строку

        System.out.println(age);
        System.out.println(temp);

        // конкатенация

        String num = "num  = " + 345;
        System.out.println(num);


    }
}
