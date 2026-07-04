package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TasksTest {
    @Test
    void factorial_5_returns120() {
        assertEquals(120, Tasks.factorial(5));
    }

    @Test
    void factorial_0_returns1() {
        assertEquals(1, Tasks.factorial(0));
    }

    @Test
    void factorial_negative_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> Tasks.factorial(-1));
    }

    @Test
    @DisplayName("Площадь треугольника равна 6 (3,4,5)")
    void areaTriangle_3_4_5_return_6(){
        assertEquals(6.0, Tasks.areaTriangle(3,4,5),0.001);
    }

    @Test
    @DisplayName("Треугольник 0,1,3 выбрасывает исключение")
    void triangleArea_0_1_3_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> Tasks.areaTriangle(0, 1, 3));
    }

    @Test
    @DisplayName("Сложение")
    void add_2_3_returns_5() {
        assertEquals(5, Tasks.add(2, 3));
    }

    @Test
    @DisplayName("Вычитание")
    void subtract_5_3_returns_2() {
        assertEquals(2, Tasks.subtract(5, 3));
    }

    @Test
    @DisplayName("Умножение")
    void multiply_4_5_returns_20() {
        assertEquals(20, Tasks.multiply(4, 5));
    }

    @Test
    @DisplayName("Деление")
    void divide_10_2_returns5() {
        assertEquals(5.0, Tasks.divide(10, 2));
    }

    @Test
    @DisplayName("Деление на ноль")
    void divide_0_throwsException() {
        assertThrows(IllegalArgumentException.class, () -> Tasks.divide(10, 0));
    }

    @Test
    @DisplayName("Сравнение: a > b")
    void compare_5_3_returns1() {
        assertEquals(1, Tasks.compare(5, 3));
    }

    @Test
    @DisplayName("Сравнение: a == b")
    void compare_3_3_returns0() {
        assertEquals(0, Tasks.compare(3, 3));
    }

    @Test
    @DisplayName("Сравнение: a < b")
    void compare_2_5_returnsMinus1() {
        assertEquals(-1, Tasks.compare(2, 5));
    }


}
