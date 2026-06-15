package org.example;


public class Product {

    private String name;
    private String date;
    private String producer;
    private String country;
    private int price;
    private boolean booking;

    //Конструктор для заполнения объекта полями класса
    public Product (String name,
                    String date,
                    String producer,
                    String country,
                    int price,
                    boolean booking){
        this.name = name;
        this.date = date;
        this.producer = producer;
        this.country = country;
        this.price = price;
        this.booking = booking;

    }

    public void printProduct () {
        System.out.println(name + " " + date + " " + producer + " " + country + " " + price + " " + booking);

    }

}



