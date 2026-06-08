package org.example;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        String a = new String(new char[] {'l', 'u', 'c', 'k'});
        System.out.println(a);

        char b = a.charAt(3);
        System.out.println(b);

        String c = a.toUpperCase();
        System.out.println(c);

        int d = a.length();
        System.out.println(d);

        String i = String.valueOf(d);
        System.out.println(i + " тип данных - String");

        if (d == 4) {
            System.out.println("Условие выполено - поэтому ты видешь это сообщение");
        }

        switch (d = 4) {
            case 2:
                System.out.println("равно 2-м");
                break;
            case 3:
                System.out.println("равно 3-м");
                break;
            case 4:
                System.out.println("равно 4-м");

        }

    }


}
