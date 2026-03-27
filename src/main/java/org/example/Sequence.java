package org.example;

public class Sequence {
    static void main(String[] args) {
        int num = 2345;
        String numStr = num + "";
        String[] numbers = numStr.split("");

        boolean isSequence = true;
        for (int i = 0; i < numbers.length - 1; i++) {
            if (Integer.parseInt(numbers[i + 1]) - Integer.parseInt(numbers[i]) != 1) {
                System.out.println(num + " - bad");
                isSequence = false;
                break;
            }
        }
        if (isSequence) System.out.println(num + " - ok");
    }
}
