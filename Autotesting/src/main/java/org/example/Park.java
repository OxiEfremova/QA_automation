package org.example;

// класс парк, к нему будут привязаны объекты класса аттракционы
public class Park {

    // класс аттракцион - по этой инструкции будут созданы объекты, которые в свою очередь
    //будут принадлежать классу парк.
     class Attraction {
        private String name;
        private String workingHours;
        private int price;

        //создаем конструктор (передает поля класса объектам)
        public Attraction (String name,
                           String workingHours,
                           int price) {
            this.name = name;
            this.workingHours = workingHours;
            this.price = price;
        }

        // создаем метод для вывода инфо в консоль
        public void printAttraction (){
            System.out.println(name + " " + workingHours + " " + price + "руб.");
        }




    }



}
