package org.example;

public class Rectangle implements Shape {
    private double width;
    private double height;
    private String fillColor;
    private String borderColor;

    public Rectangle (double weight, double height, String fillColor, String borderColor) {
        this.width = weight;
        this.height = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public String getFillColor() {
        return fillColor;
    }

    @Override
    public String getBorderColor() {
        return borderColor;
    }

    @Override
    public double calculatePerimeter() {
        double perimeter = 2 * (width + height);
        return perimeter;
    }

    @Override
    public double calculateArea () {
        double area = width * height;
        return area;
    }

    @Override
    public String typeShape() {
        String typeShape = "Прямоугольник";
        return typeShape;
    }




}
