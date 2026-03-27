package org.example;

public class News {
    static void main() {

        int numberOfNews = 1234;
        System.out.println(getNumberOfPages(numberOfNews));
    }

    public static int getNumberOfPages(int numberOfNews) {
        double maxNews = 10.0;

        return (int) Math.ceil(numberOfNews / maxNews);
    }
}
