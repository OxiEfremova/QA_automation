package org.example;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TasksTestNG {

    // --------------------- Факториал ---------------------
    @Test(description = "Факториал 5 должен быть 120")
    public void factorial_5_returns120() {
        Assert.assertEquals(Tasks.factorial(5), 120);
    }

    @Test(description = "Факториал 0 должен быть 1")
    public void factorial_0_returns1() {
        Assert.assertEquals(Tasks.factorial(0), 1);
    }

    @Test(description = "Факториал отрицательного числа выбрасывает исключение",
            expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Факториал отрицательного числа не определён")
    public void factorial_negative_throwsException() {
        Tasks.factorial(-1);
    }

    // --------------------- Площадь треугольника ---------------------
    @Test(description = "Площадь треугольника равна 6 (3,4,5)")
    public void areaTriangle_3_4_5_returns6() {
        Assert.assertEquals(Tasks.areaTriangle(3, 4, 5), 6.0, 0.001);
    }

    @Test(description = "Треугольник 0,1,3 выбрасывает исключение",
            expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Треугольника не существует")
    public void areaTriangle_0_1_3_throwsException() {
        Tasks.areaTriangle(0, 1, 3);
    }

    // --------------------- Арифметика ---------------------
    @Test(description = "Сложение")
    public void add_2_3_returns5() {
        Assert.assertEquals(Tasks.add(2, 3), 5);
    }

    @Test(description = "Вычитание")
    public void subtract_5_3_returns2() {
        Assert.assertEquals(Tasks.subtract(5, 3), 2);
    }

    @Test(description = "Умножение")
    public void multiply_4_5_returns20() {
        Assert.assertEquals(Tasks.multiply(4, 5), 20);
    }

    @Test(description = "Деление")
    public void divide_10_2_returns5() {
        Assert.assertEquals(Tasks.divide(10, 2), 5.0, 0.001);
    }

    @Test(description = "Деление на ноль",
            expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Деление на ноль!")
    public void divide_byZero_throwsException() {
        Tasks.divide(10, 0);
    }

    // --------------------- Сравнение ---------------------
    @Test(description = "Сравнение: a > b")
    public void compare_5_3_returns1() {
        Assert.assertEquals(Tasks.compare(5, 3), 1);
    }

    @Test(description = "Сравнение: a == b")
    public void compare_3_3_returns0() {
        Assert.assertEquals(Tasks.compare(3, 3), 0);
    }

    @Test(description = "Сравнение: a < b")
    public void compare_2_5_returnsMinus1() {
        Assert.assertEquals(Tasks.compare(2, 5), -1);
    }
}