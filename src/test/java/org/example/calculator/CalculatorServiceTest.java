package org.example.calculator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorServiceTest {

    private final CalculatorService service = new CalculatorService();

    @Test
    void shouldAddNumbers() {
        assertEquals(5, service.add(2, 3));
    }

    @Test
    void shouldSubtractNumbers() {
        assertEquals(1, service.subtract(3, 2));
    }

    @Test
    void shouldMultiplyNumbers() {
        assertEquals(6, service.multiply(2, 3));
    }

    @Test
    void shouldDivideNumbers() {
        assertEquals(4, service.divide(8, 2));
    }

    @Test
    void shouldThrowExceptionWhenDivideByZero() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> service.divide(10, 0)
        );
        assertEquals("Деление на ноль запрещено", ex.getMessage());
    }

    @Test
    void shouldReturnTrueForPositiveNumber() {
        assertTrue(service.isPositive(10));
    }

    @Test
    void shouldReturnFalseForZero() {
        assertFalse(service.isPositive(0));
    }

    @Test
    void shouldReturnFalseForNegativeNumber() {
        assertFalse(service.isPositive(-5));
    }
}