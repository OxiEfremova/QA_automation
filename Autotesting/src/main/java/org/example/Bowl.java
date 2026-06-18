package org.example;

public class Bowl {

    private int amountFood;

    public Bowl () {
        this.amountFood = amountFood;
    }

    public int getAmountFood() {
        return amountFood;
    }

    public void addFood (int amount) {
        amountFood += amount;
        System.out.println("В миске: " + amountFood);
    }

    public boolean subtractFood(int amount) {

        if (amountFood >= amount) {
            amountFood -= amount;
            return true;
        } else {
            System.out.println("В миске не хватает еды");
            return false;
        }
    }
}
