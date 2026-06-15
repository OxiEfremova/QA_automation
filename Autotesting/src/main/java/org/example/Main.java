package org.example;

public class Main {
    public static void main(String[] args) {

        //---------------------------------------Product---------------------------------------------------------

        Product[] productsArray = new Product[5];
        productsArray[0] = new Product ("Samsung S25 Ultra", "01.02.2025","Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product ("Samsung S90", "16.05.2024","Samsung Corp.", "Korea", 22000, true);
        productsArray[2] = new Product ("Samsung S95", "19.04.2026","Samsung Corp.", "Korea", 79000, true);
        productsArray[3] = new Product ("Samsung A80", "16.05.2024","Samsung Corp.", "Korea", 105000, false);
        productsArray[4] = new Product ("Samsung A10 MAX", "17.05.2022","Samsung Corp.", "Korea", 11200, true);

        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].printProduct();
        }

        //---------------------------------------Park---------------------------------------------------------

        //создаем объект парка
        Park park1 = new Park();

        //создаем объект аттракционов через объект парка (park1)
        Park.Attraction attraction1 = park1.new Attraction("Автодром", "c 09:00 до 21:00", 350);
        Park.Attraction attraction2 = park1.new Attraction("Карусель", "c 09:00 до 21:00", 400);
        Park.Attraction attraction3 = park1.new Attraction("Лодочная станция", "c 09:00 до 21:00", 200);

        //вызываем метод печати аттаркционов через переменную, созданного объекта inner класса
        attraction1.printAttraction();
        attraction2.printAttraction();
        attraction3.printAttraction();


    }
}
