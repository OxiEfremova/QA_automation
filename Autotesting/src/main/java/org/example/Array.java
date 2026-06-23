package org.example;

public class Array {

    public static int sumArray(String[][] array) throws MyArraySizeException, MyArrayDataException {
        // 1. Проверяем количество строк
        if (array.length != 4) {
            throw new MyArraySizeException("Массив должен иметь 4 строки, а не " + array.length);
        }

        // 2. Проверяем количество столбцов в каждой строке
        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new MyArraySizeException("Строка " + i + " должна иметь 4 столбца, а имеет " + array[i].length);
            }
        }

        // 3. Суммируем
        int sum = 0;
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                try {
                    sum += Integer.parseInt(array[i][j]);
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("В ячейке [" + i + "][" + j + "] не число: " + array[i][j]);
                }
            }
        }
        return sum;
    }
}