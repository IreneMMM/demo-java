package org.example;

public class Calculator {
    public static void main(String[] args) {

        int firstNum = Integer.parseInt(args[0]);
        int secondNum = Integer.parseInt(args[1]);
        String operator = args[2];
        int result;


        switch (operator) {
            case "+":
                result = firstNum + secondNum;
                System.out.println(result);
                break;

            case "-":
                result = firstNum - secondNum;
                System.out.println(result);
                break;

            case "*":
                result = firstNum * secondNum;
                System.out.println(result);
                break;

            case "/":
                result = firstNum / secondNum;
                System.out.println(result);

                if (secondNum == 0) {
                    System.out.println("На ноль делить нельзя!");
                    break;
                }
        }
    }
}
