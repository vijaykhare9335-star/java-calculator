package com.chatura.calculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    private final Calculator calc = new Calculator();

    @Test
    void addsTwoNumbers() {
        assertEquals(15, calc.add(10, 5));
    }

    @Test
    void dividesNumbers() {
        assertEquals(2.0, calc.divide(10, 5));
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(
                ArithmeticException.class,
                () -> calc.divide(10, 0)
        );
    }
}