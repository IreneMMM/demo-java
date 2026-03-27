package org.example;

public class Conversion {
    public static void main() {
        byte b;
        int i = 257;
        double d = 323.142;

        System.out.println(b=(byte) i); //1 - берется только последний байт
        System.out.println(i = (int) d); //323 - отбрасывается дробная часть
        System.out.println(b = (byte) d);//67 =double -> int (323)  -> byte (256+67) ->67

        byte c = (byte)130;
        System.out.println(c); // -126 --> 130 = 10000010 или 130 - 256 = -126
    }
}
