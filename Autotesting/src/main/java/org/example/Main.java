package org.example;

public class Main {
    public static void main(String[] args) {

        // 1. Заполняем массив числами от 1 до 16
        String[][] correctArray = new String[4][4];
        int counter = 1;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                correctArray[i][j] = String.valueOf(counter++);
            }
        }

        // 2. Вызываем метод и обрабатываем исключения
        try {
            int result = Array.sumArray(correctArray);
            System.out.println("Сумма элементов: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        // 3. ArrayIndexOutOfBoundsException
        try {
            int[] smallArray = new int[2];
            System.out.println(smallArray[10]); // выход за границы
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Поймано ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
    }
}