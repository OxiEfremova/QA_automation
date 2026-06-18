package org.example;

public class Animal {

    private String name; //нужно сделать private  и получать инфо через метод get и задавать выражение через set
    static int counter; // объявляем переменную для хранения значения счетчика

    public Animal (String name) {
        this.name = name;
        counter++; // Каждый раз при создании объекта счетчик будет передавать данные в переменную counter
    }

    public String getName() {
        return name;
    }
    public static int getCounter() {
        return counter;
    }

    public void run (int distance) {
        System.out.println("Животное может бежать");
    }

    public void swim (int distance) {
        System.out.println("Животное может плыть");
    }

    public static void count (){
        System.out.println("Всего животных: " + counter);

    }

}
