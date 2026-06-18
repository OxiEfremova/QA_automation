package org.example;

public class Cat extends Animal{

    private static int counterCat;
    private boolean fullness = false;


    public Cat (String name) {
        super(name);
        fullness = false;
        counterCat++;
    }

    public boolean getFullness() {
        return fullness;
    }

    @Override
    public void run (int distance) {
        if (distance >= 0 && distance <= 200) {
            System.out.println(this.getName() + " пробежал " + distance + " метров");
        } else {
            System.out.println(this.getName() + " не может пробежать " + distance + " метров");
        }
    }

    @Override
    public void swim (int distance) {
        System.out.println(getName() + " не умеет плавать");
    }


    public static void countCat (){
        System.out.println("Всего котов: " + counterCat);

    }

    public void eat (Bowl bowl, int amount) {

        if (bowl.subtractFood(amount)) {
            fullness = true;
            System.out.println(getName() + " сыт(a)");
        } else {
            System.out.println(getName() + " все еще голоден(a)");
       }
    }




}
