package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {

        // создаем коллекцию студентов
        ArrayList<Student> students = new ArrayList<>();

        // наполняем коллекцию студентами + задаем для него оценки

        //1 студент

        ArrayList<Integer> grades1 = new ArrayList<>();
        grades1.add(5);
        grades1.add(2);
        grades1.add(4);
        grades1.add(5);

        Student student1 = new Student("Ефименко", "Анна", "Группа А", 1, grades1);
        students.add(student1);

        // 2 студент

        ArrayList<Integer> grades2 = new ArrayList<>();
        grades2.add(5);
        grades2.add(5);
        grades2.add(4);
        grades2.add(2);

        Student student2 = new Student("Корнеев", "Дмитрий", "Группа Б", 2, grades2);
        students.add(student2);

        // 3 студент

        ArrayList<Integer> grades3 = new ArrayList<>();
        grades3.add(5);
        grades3.add(5);
        grades3.add(5);
        grades3.add(5);
        grades3.add(5);
        grades3.add(5);
        grades3.add(5);

        Student student3 = new Student("Шалимова", "Варвара", "Группа В", 3, grades3);
        students.add(student3);

        removeBadStudents(students);
        promoteStudents(students);

        //
        System.out.println("\nСтуденты, перешедшие на следующий курс:");
        Set<Student> studentSet = new HashSet<>(students);
        printStudents(studentSet, 2);


        // -------------------------------2 задание------------------------------------------------------
        PhoneBook pb = new PhoneBook();

        pb.add("Шалимова", "89001234567");
        pb.add("Петров", "89161234567");
        pb.add("Иванов", "89009876543");
        pb.add("Ефремова", "89261234567");

        pb.get("Шалимова");
        pb.get("Петров");
        pb.get("Котович");
        pb.get("Смирнов");
    }




        // метод для удаления студента с баллом меньше 3
        public static void removeBadStudents(ArrayList<Student> students) {
            for (int i = students.size() - 1; i >= 0; i--) {
                Student s = students.get(i);
                if (s.averageGrade() < 3.0) {
                    students.remove(i);
                }
            }
        }

        // метод для перевода студента с баллом >= 3 на след. курс
        public static void promoteStudents(ArrayList<Student> students) {
            for (int i = 0; i < students.size(); i++) {
                Student s = students.get(i);
                if (s.averageGrade() >= 3.0) {
                    s.setCourse(s.getCourse() + 1);
                }
            }
        }

        // метод для печати в консоль списка студенктов с номером курса
        public static void printStudents(Set<Student> students, int course) {
            // Превращаем коллекцию в массив
            Student[] array = students.toArray(new Student[0]);

            for (int i = 0; i < array.length; i++) {
                Student s = array[i];
                if (s.getCourse() == course) {
                    System.out.println(s.getFirstName() + " " + s.getLastName() + " - перешел(а) на " + s.getCourse() + " курс");
                }
            }
        }



    }

