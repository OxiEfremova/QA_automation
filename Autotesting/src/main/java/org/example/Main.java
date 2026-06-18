package org.example;

public class Main
{
    public static void main( String[] args ) {

        //1 задание

        Animal cat1 = new Cat ("Барсик");
        cat1.run(-100);
        cat1.swim(100);

        Animal dog1 = new Dog("Бобик");
        dog1.run(1000);
        dog1.swim(10);


        Bowl bowl = new Bowl();
        bowl.addFood(90);

        Cat [] catsArray = {
                new Cat ("Том"),
                new Cat("Мотя"),
                new Cat("Снежок"),
                new Cat("Сара"),
                new Cat("Баффи"),
                new Cat("Мурзик"),
                new Cat("Дик"),
                new Cat("Боня"),
                new Cat("Масик"),
                new Cat ("Мотя")
        };

        for (int i = 0; i < catsArray.length; i++) {
            catsArray[i].eat(bowl, 10);
        }

        Animal.count();
        Cat.countCat();
        Dog.countDog();

        // 2 задание

        Circle circle1 = new Circle(10, "Красный", "Синий");
        circle1.printInfo();

        Rectangle rectangle1 = new Rectangle(10, 20, "Желтый", "Белый");
        rectangle1.printInfo();

        Triangle triangle1 = new Triangle(3,4,3,"Фиолетовый", "Розовый");
        triangle1.printInfo();


    }

}
