package org.example;

public class DemoString {
    static void main(String[] args) {
        char[] data1 = {'a', 'b', 'c'};
        String str1 = new String(data1, 1, 2);
        System.out.println(str1); //bc

        System.out.println('\u004A'); //J

        String name = "valera";
        System.out.println(name.length());

        String name2 = "VALERa";
        if(name.equals(name2)) {
            System.out.println("name==name2");
        }
        if(name.equalsIgnoreCase(name2)) {
            System.out.println("name==name2 ignore cases");
        }
    }
}
