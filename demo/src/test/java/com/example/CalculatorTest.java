package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator Tests")
public class CalculatorTest {

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("Should add two positive numbers")
    void testAddPositiveNumbers() {
        int result = calculator.add(10, 5);
        assertEquals(15, result, "10 + 5 should equal 15");
    }

    @Test
    @DisplayName("Should add positive and negative numbers")
    void testAddPositiveAndNegativeNumbers() {
        int result = calculator.add(10, -3);
        assertEquals(7, result, "10 + (-3) should equal 7");
    }

    @Test
    @DisplayName("Should add two negative numbers")
    void testAddNegativeNumbers() {
        int result = calculator.add(-5, -3);
        assertEquals(-8, result, "(-5) + (-3) should equal -8");
    }

    @Test
    @DisplayName("Should subtract two positive numbers")
    void testSubtractPositiveNumbers() {
        int result = calculator.subtract(10, 5);
        assertEquals(5, result, "10 - 5 should equal 5");
    }

    @Test
    @DisplayName("Should subtract negative from positive")
    void testSubtractNegativeFromPositive() {
        int result = calculator.subtract(10, -3);
        assertEquals(13, result, "10 - (-3) should equal 13");
    }

    @Test
    @DisplayName("Should subtract positive from negative")
    void testSubtractPositiveFromNegative() {
        int result = calculator.subtract(-5, 3);
        assertEquals(-8, result, "(-5) - 3 should equal -8");
    }

    @Test
    @DisplayName("Should multiply two positive numbers")
    void testMultiplyPositiveNumbers() {
        int result = calculator.multiply(6, 7);
        assertEquals(42, result, "6 * 7 should equal 42");
    }

    @Test
    @DisplayName("Should multiply positive and negative numbers")
    void testMultiplyPositiveAndNegativeNumbers() {
        int result = calculator.multiply(5, -4);
        assertEquals(-20, result, "5 * (-4) should equal -20");
    }

    @Test
    @DisplayName("Should multiply by zero")
    void testMultiplyByZero() {
        int result = calculator.multiply(10, 0);
        assertEquals(0, result, "10 * 0 should equal 0");
    }

    @Test
    @DisplayName("Should multiply two negative numbers")
    void testMultiplyNegativeNumbers() {
        int result = calculator.multiply(-3, -4);
        assertEquals(12, result, "(-3) * (-4) should equal 12");
    }

    @Test
    @DisplayName("Should divide two positive numbers")
    void testDividePositiveNumbers() {
        int result = calculator.divide(15, 3);
        assertEquals(5, result, "15 / 3 should equal 5");
    }

    @Test
    @DisplayName("Should divide positive by negative")
    void testDividePositiveByNegative() {
        int result = calculator.divide(20, -4);
        assertEquals(-5, result, "20 / (-4) should equal -5");
    }

    @Test
    @DisplayName("Should divide negative by positive")
    void testDivideNegativeByPositive() {
        int result = calculator.divide(-12, 3);
        assertEquals(-4, result, "(-12) / 3 should equal -4");
    }

    @Test
    @DisplayName("Should divide two negative numbers")
    void testDivideNegativeNumbers() {
        int result = calculator.divide(-15, -3);
        assertEquals(5, result, "(-15) / (-3) should equal 5");
    }

    @Test
    @DisplayName("Should throw exception when dividing by zero")
    void testDivideByZero() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(10, 0);
        });

        String expectedMessage = "Cannot divide by zero!";
        String actualMessage = exception.getMessage();

        assertEquals(expectedMessage, actualMessage, "Exception message should match");
    }

    @Test
    @DisplayName("Should handle integer division truncation")
    void testIntegerDivisionTruncation() {
        int result = calculator.divide(7, 2);
        assertEquals(3, result, "7 / 2 should equal 3 (integer division)");
    }

    @Test
    @DisplayName("Should handle division resulting in zero")
    void testDivisionResultingInZero() {
        int result = calculator.divide(0, 5);
        assertEquals(0, result, "0 / 5 should equal 0");
    }
}