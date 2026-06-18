package org.example;

public class Dog extends Animal{

    private static int counterDog;

    public Dog (String name) {
        super(name); //обращаемся к конструктору родителя, так как поле private
        counterDog++;

    }

    @Override
    public void run (int distance) {
        if (distance >= 0 && distance <= 500){
            System.out.println(this.getName() + " пробежал " + distance + " метров");
        } else {
            System.out.println(this.getName() + " не может пробежать " + distance + " метров");
        }
    }

    @Override
    public void swim (int distance) {
        if (distance >= 0 && distance <= 10) {
            System.out.println(this.getName() + " проплыл " + distance + " метров");
        } else {
            System.out.println(this.getName() + " не может проплыть " + distance + " метров");
        }
    }
    public static void countDog() {
        System.out.println("Всего собак: " + counterDog);
    }
}
