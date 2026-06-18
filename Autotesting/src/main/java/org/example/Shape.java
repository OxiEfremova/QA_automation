package org.example;

public interface Shape {

    double calculatePerimeter();
    double calculateArea();
    String getFillColor();
    String getBorderColor();
    String typeShape ();
    default void printInfo () {
        System.out.println("Периметр фигуры (" + typeShape() + "): " + calculatePerimeter());
        System.out.println("Цвет заливки: " + getFillColor());
        System.out.println("Цвет границы: " + getBorderColor());
        System.out.println("Площадь фигуры (" + typeShape() + "): " + calculateArea());
    }

}
