package org.example;

import java.util.ArrayList;

public class Student {
    // Создали поля класса
    private String firstName;
    private String lastName;
    private String group;
    private int course;
    private ArrayList<Integer> grades; // создали коллекцию для хранения оценок по предметам

    // сделали геттеры для доступа к приватным полям класса
    public String getGroup() {
        return group;
    }

    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }

    public int getCourse() {
        return course;
    }
    // с коллекцией работаем как с одним объектом
    public ArrayList<Integer> getGrades() {
        return grades;
    }

    // сделали сеттеры для установления значения
    public void setCourse(int course) {
        this.course = course;
    }

    public Student (String firstName,
                    String lastName,
                    String group,
                    int course,
                    ArrayList<Integer> grades){
        this.firstName = firstName;
        this.lastName = lastName;
        this.group = group;
        this.course = course;
        this.grades = grades;
    }

    // метод для вычисления среднего балла

    public double averageGrade() {
        if (grades == null || grades.isEmpty()) {
            return 0.0;
        }
        int sum = 0;
        for (int i = 0; i < grades.size(); i++) {
            int g = grades.get(i);   // берём оценку по индексу i
            sum += g;
        }
        return (double) sum / grades.size();
    }






}
