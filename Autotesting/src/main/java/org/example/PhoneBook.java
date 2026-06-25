package org.example;

import java.util.*;

public class PhoneBook {

    private Map<String, ArrayList<String>> phoneBook;

    // конструктор для создания объекта справочник
    public PhoneBook() {
        phoneBook = new HashMap<>();
    }

    // метод для добавления номера

    public void add(String lastName, String phone) {
        ArrayList<String> numbers = phoneBook.get(lastName);

        if (numbers == null) {
            numbers = new ArrayList<>();
            numbers.add(phone);
            phoneBook.put(lastName, numbers);
        }
        numbers.add(phone);
    }

    // поиск номеров
    public void get(String lastName) {
        ArrayList<String> numbers = phoneBook.get(lastName);

        if (numbers == null || numbers.isEmpty()) {
            System.out.println("Абонент с фамилией " + lastName + " не найден.");
        } else {
            System.out.println("Номера для " + lastName + ":");
            for (String number : numbers) {
                System.out.println(number);
            }
        }
    }


}
