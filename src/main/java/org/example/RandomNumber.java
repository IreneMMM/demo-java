package org.example;

import java.util.Random;

public class RandomNumber {
    static void main(String[] args) {
        int resalt = getRandomNumber(3);
        if(resalt == 0){
            System.out.println("Введите число больше 0");
        } else {
            System.out.println(resalt);
        }
    }

    public static int getRandomNumber(int numberOfSymbols){
        int number;
        if (numberOfSymbols <= 0){
            return 0;
        } else {
            int minBound = (int) Math.pow(10,numberOfSymbols-1);
            int maxBound = (int) Math.pow(10,numberOfSymbols);

            Random generator = new Random();
            number = generator.nextInt(maxBound - minBound + 1) + minBound;
            return number;
        }
    }
}
