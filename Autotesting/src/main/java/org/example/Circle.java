package org.example;

public class Circle implements Shape {
    private static final double PI = 3.14;
    private double radius;
    private String fillColor;
    private String borderColor;

    public Circle (
            double radius,
            String fillColor,
            String borderColor) {

        this.radius = radius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }


    @Override
    public String getFillColor () {
        return fillColor;
    }

    @Override
    public String getBorderColor (){
        return borderColor;
    }

    @Override
    public double calculateArea() {
        double area = PI * radius * radius;
        return area;
    }

    @Override
    public double calculatePerimeter() {
       double perimeter = 2 * PI * radius;
       return perimeter;

    }

    @Override
    public String typeShape() {
        String typeShape = "Круг";
        return typeShape;
    }



}
